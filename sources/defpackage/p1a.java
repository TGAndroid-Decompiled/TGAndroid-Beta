package defpackage;

import android.util.SparseArray;
import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p1a implements RequestDelegate {
    public final byte a;
    public final t1a b;
    public final TLRPC.EncryptedChat c;

    public p1a(t1a t1aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        wi7 messagesStorage;
        byte[] bArr;
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = t1aVar.e;
                if (jxbVar == null) {
                    bmd bmdVar = (bmd) tLObject;
                    if (tLObject instanceof cmd) {
                        byte[] bArr2 = bmdVar.p;
                        int i = bmdVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
                            sparseArray.remove(encryptedChat.id);
                            t1aVar.f(encryptedChat.id, false);
                            return;
                        }
                        wi7 messagesStorage2 = t1aVar.getMessagesStorage();
                        byte[] bArr3 = bmdVar.p;
                        messagesStorage2.K();
                        messagesStorage2.y = bArr3;
                        wi7 messagesStorage3 = t1aVar.getMessagesStorage();
                        int i2 = bmdVar.g;
                        messagesStorage3.K();
                        messagesStorage3.H = i2;
                        wi7 messagesStorage4 = t1aVar.getMessagesStorage();
                        int i3 = bmdVar.version;
                        messagesStorage4.K();
                        messagesStorage4.x = i3;
                        wi7 messagesStorage5 = t1aVar.getMessagesStorage();
                        wi7 messagesStorage6 = t1aVar.getMessagesStorage();
                        messagesStorage6.K();
                        int i4 = messagesStorage6.x;
                        wi7 messagesStorage7 = t1aVar.getMessagesStorage();
                        messagesStorage7.K();
                        int i5 = messagesStorage7.H;
                        wi7 messagesStorage8 = t1aVar.getMessagesStorage();
                        messagesStorage8.K();
                        messagesStorage5.a.b(new rq1(messagesStorage5, i4, i5, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr4 = new byte[256];
                    for (int i6 = 0; i6 < 256; i6++) {
                        bArr4[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ bmdVar.random[i6]);
                    }
                    encryptedChat.a_or_b = bArr4;
                    encryptedChat.seq_in = -1;
                    encryptedChat.seq_out = 0;
                    wi7 messagesStorage9 = t1aVar.getMessagesStorage();
                    messagesStorage9.K();
                    BigInteger bigInteger = new BigInteger(1, messagesStorage9.y);
                    t1aVar.getMessagesStorage().K();
                    BigInteger modPow = BigInteger.valueOf(messagesStorage.H).modPow(new BigInteger(1, bArr4), bigInteger);
                    BigInteger bigInteger2 = new BigInteger(1, encryptedChat.g_a);
                    if (!Utilities.x(bigInteger2, bigInteger)) {
                        sparseArray.remove(encryptedChat.id);
                        t1aVar.f(encryptedChat.id, false);
                        return;
                    }
                    byte[] byteArray = modPow.toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr5 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr5, 0, 256);
                        byteArray = bArr5;
                    }
                    byte[] byteArray2 = bigInteger2.modPow(new BigInteger(1, bArr4), bigInteger).toByteArray();
                    if (byteArray2.length > 256) {
                        bArr = new byte[256];
                        System.arraycopy(byteArray2, byteArray2.length - 256, bArr, 0, 256);
                    } else {
                        if (byteArray2.length < 256) {
                            bArr = new byte[256];
                            System.arraycopy(byteArray2, 0, bArr, 256 - byteArray2.length, byteArray2.length);
                            for (int i7 = 0; i7 < 256 - byteArray2.length; i7++) {
                                bArr[i7] = 0;
                            }
                        }
                        byte[] n = Utilities.n(byteArray2);
                        byte[] bArr6 = new byte[8];
                        System.arraycopy(n, n.length - 8, bArr6, 0, 8);
                        encryptedChat.auth_key = byteArray2;
                        encryptedChat.key_create_date = t1aVar.getConnectionsManager().getCurrentTime();
                        ?? tLMethod = new TLMethod();
                        tLMethod.g_b = byteArray;
                        ?? tLObject2 = new TLObject();
                        tLMethod.peer = tLObject2;
                        tLObject2.chat_id = encryptedChat.id;
                        tLObject2.access_hash = encryptedChat.access_hash;
                        tLMethod.key_fingerprint = Utilities.g(bArr6);
                        t1aVar.getConnectionsManager().sendRequest(tLMethod, new p1a(t1aVar, encryptedChat, (byte) 1), 64);
                        return;
                    }
                    byteArray2 = bArr;
                    byte[] n2 = Utilities.n(byteArray2);
                    byte[] bArr62 = new byte[8];
                    System.arraycopy(n2, n2.length - 8, bArr62, 0, 8);
                    encryptedChat.auth_key = byteArray2;
                    encryptedChat.key_create_date = t1aVar.getConnectionsManager().getCurrentTime();
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.g_b = byteArray;
                    ?? tLObject22 = new TLObject();
                    tLMethod2.peer = tLObject22;
                    tLObject22.chat_id = encryptedChat.id;
                    tLObject22.access_hash = encryptedChat.access_hash;
                    tLMethod2.key_fingerprint = Utilities.g(bArr62);
                    t1aVar.getConnectionsManager().sendRequest(tLMethod2, new p1a(t1aVar, encryptedChat, (byte) 1), 64);
                    return;
                }
                sparseArray.remove(encryptedChat.id);
                return;
            default:
                t1aVar.e.remove(encryptedChat.id);
                if (jxbVar == null) {
                    TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) tLObject;
                    encryptedChat2.auth_key = encryptedChat.auth_key;
                    encryptedChat2.user_id = encryptedChat.user_id;
                    encryptedChat2.seq_in = encryptedChat.seq_in;
                    encryptedChat2.seq_out = encryptedChat.seq_out;
                    encryptedChat2.key_create_date = encryptedChat.key_create_date;
                    encryptedChat2.key_use_count_in = encryptedChat.key_use_count_in;
                    encryptedChat2.key_use_count_out = encryptedChat.key_use_count_out;
                    t1aVar.getMessagesStorage().c2(encryptedChat2);
                    t1aVar.getMessagesController().k4(encryptedChat2, false);
                    pm.h3(new n1a(t1aVar, encryptedChat2, (byte) 1));
                    return;
                }
                return;
        }
    }
}
