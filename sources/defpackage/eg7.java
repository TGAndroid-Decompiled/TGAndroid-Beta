package defpackage;

import android.graphics.Typeface;
import android.os.Bundle;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class eg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public eg7(s78 s78Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, t78 t78Var, TLRPC.TL_error tL_error, it4 it4Var) {
        this.a = (byte) 16;
        this.b = s78Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = t78Var;
        this.d = tL_error;
        this.n = it4Var;
    }

    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        int i;
        boolean z2;
        int i2;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        l5a l5aVar = (l5a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        ca7 ca7Var = (ca7) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i3 = encryptedChat.layer;
            Typeface typeface = am.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i3 & 65535), Math.max(46, am.Y0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i4 = encryptedChat.seq_in;
            if (i4 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == l5aVar.getUserConfig().e()) {
                            encryptedChat.seq_out = 1;
                            i4 = -2;
                            encryptedChat.seq_in = -2;
                        } else {
                            i4 = -1;
                            encryptedChat.seq_in = -1;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    lf4.g(e, z);
                    return;
                }
            }
            int i5 = message.seq_in;
            if (i5 == 0 && message.seq_out == 0) {
                if (i4 <= 0) {
                    i4 += 2;
                }
                tL_decryptedMessageLayer.in_seq_no = i4;
                int i6 = encryptedChat.seq_out;
                tL_decryptedMessageLayer.out_seq_no = i6;
                encryptedChat.seq_out = i6 + 2;
                int i7 = encryptedChat.key_create_date;
                if (i7 == 0) {
                    i7 = l5aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i7;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i7 >= l5aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        zk7 messagesStorage = l5aVar.getMessagesStorage();
                        messagesStorage.a.b(new jx6((Object) messagesStorage, (Object) encryptedChat, false, (byte) 4));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        zk7 messagesStorage2 = l5aVar.getMessagesStorage();
                        messagesStorage2.a.b(new hn2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    l5aVar.o(encryptedChat);
                }
                zk7 messagesStorage3 = l5aVar.getMessagesStorage();
                messagesStorage3.a.b(new jx6((Object) messagesStorage3, (Object) encryptedChat, false, (byte) 4));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                zk7 messagesStorage22 = l5aVar.getMessagesStorage();
                messagesStorage22.a.b(new hn2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i5;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (o21.a) {
                lf4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
            }
            int objectSize = tL_decryptedMessageLayer.getObjectSize();
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize + 4);
            nativeByteBuffer.writeInt32(objectSize);
            tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer);
            int length = nativeByteBuffer.length();
            if (length % 16 != 0) {
                i = 16 - (length % 16);
            } else {
                i = 0;
            }
            int nextInt = i + ((secureRandom.nextInt(3) + 2) << 4);
            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length + nextInt);
            nativeByteBuffer.position(0);
            nativeByteBuffer2.writeBytes(nativeByteBuffer);
            if (nextInt != 0) {
                byte[] bArr2 = new byte[nextInt];
                secureRandom.nextBytes(bArr2);
                nativeByteBuffer2.writeBytes(bArr2);
            }
            byte[] bArr3 = new byte[16];
            if (encryptedChat.admin_id != l5aVar.getUserConfig().e()) {
                z2 = true;
            } else {
                z2 = false;
            }
            byte[] bArr4 = encryptedChat.auth_key;
            if (z2) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i2, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            it4 z3 = it4.z(2, z2, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) z3.b, (byte[]) z3.c, true, false, 0, nativeByteBuffer2.limit());
            NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
            nativeByteBuffer2.position(0);
            nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
            nativeByteBuffer3.writeBytes(bArr3);
            nativeByteBuffer3.writeBytes(nativeByteBuffer2);
            nativeByteBuffer2.reuse();
            nativeByteBuffer3.position(0);
            if (inputEncryptedFile == null) {
                if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                    TLRPC.TL_messages_sendEncryptedService tL_messages_sendEncryptedService = new TLRPC.TL_messages_sendEncryptedService();
                    tL_messages_sendEncryptedService.data = nativeByteBuffer3;
                    tL_messages_sendEncryptedService.random_id = decryptedMessage.random_id;
                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                    tL_messages_sendEncryptedService.peer = tL_inputEncryptedChat;
                    tL_inputEncryptedChat.chat_id = encryptedChat.id;
                    tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                    tL_messages_sendEncryptedFile = tL_messages_sendEncryptedService;
                } else {
                    TLRPC.TL_messages_sendEncrypted tL_messages_sendEncrypted = new TLRPC.TL_messages_sendEncrypted();
                    tL_messages_sendEncrypted.silent = message.silent;
                    tL_messages_sendEncrypted.data = nativeByteBuffer3;
                    tL_messages_sendEncrypted.random_id = decryptedMessage.random_id;
                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat2 = new TLRPC.TL_inputEncryptedChat();
                    tL_messages_sendEncrypted.peer = tL_inputEncryptedChat2;
                    tL_inputEncryptedChat2.chat_id = encryptedChat.id;
                    tL_inputEncryptedChat2.access_hash = encryptedChat.access_hash;
                    tL_messages_sendEncryptedFile = tL_messages_sendEncrypted;
                }
            } else {
                TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile2 = new TLRPC.TL_messages_sendEncryptedFile();
                tL_messages_sendEncryptedFile2.silent = message.silent;
                tL_messages_sendEncryptedFile2.data = nativeByteBuffer3;
                tL_messages_sendEncryptedFile2.random_id = decryptedMessage.random_id;
                TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat3 = new TLRPC.TL_inputEncryptedChat();
                tL_messages_sendEncryptedFile2.peer = tL_inputEncryptedChat3;
                tL_inputEncryptedChat3.chat_id = encryptedChat.id;
                tL_inputEncryptedChat3.access_hash = encryptedChat.access_hash;
                tL_messages_sendEncryptedFile2.file = inputEncryptedFile;
                tL_messages_sendEncryptedFile = tL_messages_sendEncryptedFile2;
            }
            l5aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new ro0(l5aVar, decryptedMessage, encryptedChat, message, ca7Var, str), 64);
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.run():void");
    }

    public eg7(nu7 nu7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = nu7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public eg7(rv1 rv1Var, ce ceVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, ca7 ca7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = rv1Var;
        this.c = ceVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = ca7Var;
        this.d = tL_error;
    }

    public eg7(o5b o5bVar, TLObject tLObject, ca7 ca7Var, TLRPC.InputInvoice inputInvoice, xkc xkcVar, m41 m41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = o5bVar;
        this.f = tLObject;
        this.h = ca7Var;
        this.c = inputInvoice;
        this.e = xkcVar;
        this.n = m41Var;
        this.d = tL_error;
    }

    public eg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public eg7(TLRPC.TL_error tL_error, xkc xkcVar, TLObject tLObject, li7 li7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, xkc xkcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = xkcVar;
        this.h = tLObject;
        this.b = li7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = xkcVar2;
    }

    public eg7(LaunchActivity launchActivity, ce ceVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = ceVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
