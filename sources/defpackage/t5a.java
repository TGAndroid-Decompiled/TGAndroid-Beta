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
public final class t5a implements RequestDelegate {
    public final byte a;
    public final y5a b;
    public final TLRPC.EncryptedChat c;

    public t5a(y5a y5aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = encryptedChat;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xl7 messagesStorage;
        byte[] bArr;
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                SparseArray sparseArray = y5aVar.e;
                if (tL_error == null) {
                    abd abdVar = (abd) tLObject;
                    if (tLObject instanceof bbd) {
                        byte[] bArr2 = abdVar.p;
                        int i = abdVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
                            sparseArray.remove(encryptedChat.id);
                            y5aVar.f(encryptedChat.id, false);
                            return;
                        }
                        xl7 messagesStorage2 = y5aVar.getMessagesStorage();
                        byte[] bArr3 = abdVar.p;
                        messagesStorage2.J();
                        messagesStorage2.y = bArr3;
                        xl7 messagesStorage3 = y5aVar.getMessagesStorage();
                        int i2 = abdVar.g;
                        messagesStorage3.J();
                        messagesStorage3.H = i2;
                        xl7 messagesStorage4 = y5aVar.getMessagesStorage();
                        int i3 = abdVar.version;
                        messagesStorage4.J();
                        messagesStorage4.x = i3;
                        xl7 messagesStorage5 = y5aVar.getMessagesStorage();
                        xl7 messagesStorage6 = y5aVar.getMessagesStorage();
                        messagesStorage6.J();
                        int i4 = messagesStorage6.x;
                        xl7 messagesStorage7 = y5aVar.getMessagesStorage();
                        messagesStorage7.J();
                        int i5 = messagesStorage7.H;
                        xl7 messagesStorage8 = y5aVar.getMessagesStorage();
                        messagesStorage8.J();
                        messagesStorage5.a.b(new ir1(messagesStorage5, i4, i5, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr4 = new byte[256];
                    for (int i6 = 0; i6 < 256; i6++) {
                        bArr4[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ abdVar.random[i6]);
                    }
                    encryptedChat.a_or_b = bArr4;
                    encryptedChat.seq_in = -1;
                    encryptedChat.seq_out = 0;
                    xl7 messagesStorage9 = y5aVar.getMessagesStorage();
                    messagesStorage9.J();
                    BigInteger bigInteger = new BigInteger(1, messagesStorage9.y);
                    y5aVar.getMessagesStorage().J();
                    BigInteger modPow = BigInteger.valueOf(messagesStorage.H).modPow(new BigInteger(1, bArr4), bigInteger);
                    BigInteger bigInteger2 = new BigInteger(1, encryptedChat.g_a);
                    if (!Utilities.x(bigInteger2, bigInteger)) {
                        sparseArray.remove(encryptedChat.id);
                        y5aVar.f(encryptedChat.id, false);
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
                        encryptedChat.key_create_date = y5aVar.getConnectionsManager().getCurrentTime();
                        ?? tLMethod = new TLMethod();
                        tLMethod.g_b = byteArray;
                        ?? tLObject2 = new TLObject();
                        tLMethod.peer = tLObject2;
                        tLObject2.chat_id = encryptedChat.id;
                        tLObject2.access_hash = encryptedChat.access_hash;
                        tLMethod.key_fingerprint = Utilities.g(bArr6);
                        y5aVar.getConnectionsManager().sendRequest(tLMethod, new t5a(y5aVar, encryptedChat, (byte) 1), 64);
                        return;
                    }
                    byteArray2 = bArr;
                    byte[] n2 = Utilities.n(byteArray2);
                    byte[] bArr62 = new byte[8];
                    System.arraycopy(n2, n2.length - 8, bArr62, 0, 8);
                    encryptedChat.auth_key = byteArray2;
                    encryptedChat.key_create_date = y5aVar.getConnectionsManager().getCurrentTime();
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.g_b = byteArray;
                    ?? tLObject22 = new TLObject();
                    tLMethod2.peer = tLObject22;
                    tLObject22.chat_id = encryptedChat.id;
                    tLObject22.access_hash = encryptedChat.access_hash;
                    tLMethod2.key_fingerprint = Utilities.g(bArr62);
                    y5aVar.getConnectionsManager().sendRequest(tLMethod2, new t5a(y5aVar, encryptedChat, (byte) 1), 64);
                    return;
                }
                sparseArray.remove(encryptedChat.id);
                return;
            default:
                y5aVar.e.remove(encryptedChat.id);
                if (tL_error == null) {
                    TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) tLObject;
                    encryptedChat2.auth_key = encryptedChat.auth_key;
                    encryptedChat2.user_id = encryptedChat.user_id;
                    encryptedChat2.seq_in = encryptedChat.seq_in;
                    encryptedChat2.seq_out = encryptedChat.seq_out;
                    encryptedChat2.key_create_date = encryptedChat.key_create_date;
                    encryptedChat2.key_use_count_in = encryptedChat.key_use_count_in;
                    encryptedChat2.key_use_count_out = encryptedChat.key_use_count_out;
                    y5aVar.getMessagesStorage().b2(encryptedChat2);
                    y5aVar.getMessagesController().m4(encryptedChat2, false);
                    nm.h3(new q5a(y5aVar, encryptedChat2, (byte) 1));
                    return;
                }
                return;
        }
    }
}
