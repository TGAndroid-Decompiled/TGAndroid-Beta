package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t1a extends jh0 {
    public static volatile t1a[] r = new t1a[4];
    public final ArrayList a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public boolean n;

    public t1a(int i) {
        super(i);
        this.a = new ArrayList();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = false;
    }

    public static boolean h(org.telegram.tgnet.NativeByteBuffer r23, byte[] r24, byte[] r25, int r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1a.h(org.telegram.tgnet.NativeByteBuffer, byte[], byte[], int, boolean, boolean):boolean");
    }

    public static t1a i(int i) {
        t1a t1aVar;
        t1a t1aVar2 = r[i];
        if (t1aVar2 == null) {
            synchronized (t1a.class) {
                t1aVar = r[i];
                if (t1aVar == null) {
                    t1a[] t1aVarArr = r;
                    t1a t1aVar3 = new t1a(i);
                    t1aVarArr[i] = t1aVar3;
                    t1aVar = t1aVar3;
                }
            }
            return t1aVar;
        }
        return t1aVar2;
    }

    public final void A(Activity activity, s8d s8dVar) {
        if (s8dVar != null && activity != null) {
            if (getMessagesController().B2()) {
                rzg.b(this.currentAccount);
                return;
            }
            this.n = true;
            bf bfVar = new bf(3, null, activity);
            ?? tLMethod = new TLMethod();
            tLMethod.random_length = 256;
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.K();
            tLMethod.version = messagesStorage.x;
            bfVar.setOnCancelListener(new mu0(this, getConnectionsManager().sendRequest(tLMethod, new gv0(this, activity, bfVar, s8dVar, (byte) 18), 2), (byte) 8));
            try {
                bfVar.show();
            } catch (Exception unused) {
            }
        }
    }

    public final void a(TLRPC.EncryptedChat encryptedChat, int i) {
        int Z0 = pm.Z0(encryptedChat.layer);
        if (i <= Z0) {
            return;
        }
        if (encryptedChat.key_hash.length == 16) {
            try {
                byte[] bArr = encryptedChat.auth_key;
                byte[] o = Utilities.o(bArr.length, bArr, 0);
                byte[] bArr2 = new byte[36];
                System.arraycopy(encryptedChat.key_hash, 0, bArr2, 0, 16);
                System.arraycopy(o, 0, bArr2, 16, 20);
                encryptedChat.key_hash = bArr2;
                getMessagesStorage().c2(encryptedChat);
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        encryptedChat.layer = (encryptedChat.layer & 65535) | (i << 16);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new ug7(messagesStorage, encryptedChat, (byte) 2));
        if (Z0 < 151) {
            w(encryptedChat, null);
        }
        pm.h3(new n1a(this, encryptedChat, (byte) 2));
    }

    public final void b(TLRPC.EncryptedChat encryptedChat, ArrayList arrayList) {
        s1a s1aVar;
        TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer;
        int i;
        int i2;
        int i3 = encryptedChat.id;
        SparseArray sparseArray = this.b;
        ArrayList arrayList2 = (ArrayList) sparseArray.get(i3);
        if (arrayList2 != null) {
            Collections.sort(arrayList2, new mx9((byte) 4));
            boolean z = false;
            while (arrayList2.size() > 0 && ((i = (tL_decryptedMessageLayer = (s1aVar = (s1a) arrayList2.get(0)).b).out_seq_no) == (i2 = encryptedChat.seq_in) || i2 == i - 2)) {
                this.a(encryptedChat, tL_decryptedMessageLayer.layer);
                TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer2 = s1aVar.b;
                encryptedChat.seq_in = tL_decryptedMessageLayer2.out_seq_no;
                encryptedChat.in_seq_no = tL_decryptedMessageLayer2.in_seq_no;
                arrayList2.remove(0);
                if (s1aVar.e == 2) {
                    encryptedChat.mtproto_seq = Math.min(encryptedChat.mtproto_seq, encryptedChat.seq_in);
                }
                t1a t1aVar = this;
                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                fac l = t1aVar.l(encryptedChat2, s1aVar.c, s1aVar.a, s1aVar.b.message, s1aVar.d);
                if (l != null) {
                    arrayList.add(l);
                }
                z = true;
                this = t1aVar;
                encryptedChat = encryptedChat2;
            }
            t1a t1aVar2 = this;
            TLRPC.EncryptedChat encryptedChat3 = encryptedChat;
            if (arrayList2.isEmpty()) {
                sparseArray.remove(encryptedChat3.id);
            }
            if (z) {
                wi7 messagesStorage = t1aVar2.getMessagesStorage();
                messagesStorage.a.b(new pv6((Object) messagesStorage, (Object) encryptedChat3, true, (byte) 4));
            }
        }
    }

    public final whc c(int i, int i2, int i3, long j, TLRPC.EncryptedChat encryptedChat) {
        ?? facVar = new fac();
        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction = new TLRPC.TL_messageEncryptedAction();
        facVar.action = tL_messageEncryptedAction;
        tL_messageEncryptedAction.encryptedAction = new TLRPC.TL_decryptedMessageActionDeleteMessages();
        facVar.action.encryptedAction.random_ids.add(Long.valueOf(j));
        facVar.id = i;
        facVar.local_id = i;
        ?? tLObject = new TLObject();
        facVar.from_id = tLObject;
        tLObject.user_id = getUserConfig().e();
        facVar.unread = true;
        facVar.out = true;
        facVar.flags = 256;
        facVar.dialog_id = nth.E(encryptedChat.id);
        facVar.send_state = 1;
        facVar.seq_in = i3;
        facVar.seq_out = i2;
        facVar.peer_id = new TLObject();
        int i4 = (encryptedChat.participant_id > getUserConfig().e() ? 1 : (encryptedChat.participant_id == getUserConfig().e() ? 0 : -1));
        bnc bncVar = facVar.peer_id;
        if (i4 == 0) {
            bncVar.user_id = encryptedChat.admin_id;
        } else {
            bncVar.user_id = encryptedChat.participant_id;
        }
        facVar.date = 0;
        facVar.random_id = j;
        return facVar;
    }

    public final whc d(TLRPC.EncryptedChat encryptedChat, TLRPC.DecryptedMessageAction decryptedMessageAction) {
        ?? facVar = new fac();
        TLRPC.TL_messageEncryptedAction tL_messageEncryptedAction = new TLRPC.TL_messageEncryptedAction();
        facVar.action = tL_messageEncryptedAction;
        tL_messageEncryptedAction.encryptedAction = decryptedMessageAction;
        int i = getUserConfig().i();
        facVar.id = i;
        facVar.local_id = i;
        ?? tLObject = new TLObject();
        facVar.from_id = tLObject;
        tLObject.user_id = getUserConfig().e();
        facVar.unread = true;
        facVar.out = true;
        facVar.flags = 256;
        facVar.dialog_id = nth.E(encryptedChat.id);
        facVar.peer_id = new TLObject();
        facVar.send_state = 1;
        int i2 = (encryptedChat.participant_id > getUserConfig().e() ? 1 : (encryptedChat.participant_id == getUserConfig().e() ? 0 : -1));
        bnc bncVar = facVar.peer_id;
        if (i2 == 0) {
            bncVar.user_id = encryptedChat.admin_id;
        } else {
            bncVar.user_id = encryptedChat.participant_id;
        }
        if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
            facVar.date = 0;
        } else {
            facVar.date = getConnectionsManager().getCurrentTime();
        }
        getSendMessagesHelper().getClass();
        facVar.random_id = hba.D();
        getUserConfig().u(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(facVar);
        getMessagesStorage().p1(arrayList, false, true, true, 0, false, 0, 0L);
        return facVar;
    }

    public final void e(int i, long j, boolean z) {
        NativeByteBuffer nativeByteBuffer;
        Exception e;
        if (j == 0) {
            try {
                nativeByteBuffer = new NativeByteBuffer(12);
            } catch (Exception e2) {
                nativeByteBuffer = null;
                e = e2;
            }
            try {
                nativeByteBuffer.writeInt32(100);
                nativeByteBuffer.writeInt32(i);
                nativeByteBuffer.writeBool(z);
            } catch (Exception e3) {
                e = e3;
                qe4.g(e, true);
                j = getMessagesStorage().B(nativeByteBuffer);
                ?? tLMethod = new TLMethod();
                tLMethod.chat_id = i;
                tLMethod.delete_history = z;
                getConnectionsManager().sendRequest(tLMethod, new hv2(this, j, (byte) 6));
            }
            j = getMessagesStorage().B(nativeByteBuffer);
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.chat_id = i;
        tLMethod2.delete_history = z;
        getConnectionsManager().sendRequest(tLMethod2, new hv2(this, j, (byte) 6));
    }

    public final void f(int i, boolean z) {
        e(i, 0L, z);
    }

    public final java.util.ArrayList g(defpackage.cxb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1a.g(cxb):java.util.ArrayList");
    }

    public final void j(TLRPC.DecryptedMessage decryptedMessage, fac facVar, TLRPC.EncryptedChat encryptedChat, f1c f1cVar, String str, z77 z77Var) {
        if (decryptedMessage != null && encryptedChat.auth_key != null && !(encryptedChat instanceof TLRPC.TL_encryptedChatRequested) && !(encryptedChat instanceof TLRPC.TL_encryptedChatWaiting)) {
            getSendMessagesHelper().e0(facVar, false);
            Utilities.d.b(new yd7(this, encryptedChat, decryptedMessage, facVar, f1cVar, z77Var, str, (byte) 16));
        }
    }

    public final void k(TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia, waa waaVar) {
        for (int i = 0; i < tL_messages_sendEncryptedMultiMedia.files.size(); i++) {
            j(tL_messages_sendEncryptedMultiMedia.messages.get(i), (fac) waaVar.z.get(i), waaVar.n, tL_messages_sendEncryptedMultiMedia.files.get(i), (String) waaVar.B.get(i), (z77) waaVar.x.get(i));
        }
    }

    public final defpackage.fac l(org.telegram.tgnet.TLRPC.EncryptedChat r18, defpackage.ywb r19, int r20, org.telegram.tgnet.TLObject r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1a.l(org.telegram.tgnet.TLRPC$EncryptedChat, ywb, int, org.telegram.tgnet.TLObject, boolean):fac");
    }

    public final void m() {
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            pm.h3(new r1a(this, new ArrayList(arrayList), (byte) 1));
            ArrayList arrayList2 = new ArrayList(arrayList);
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            if (!arrayList2.isEmpty()) {
                messagesStorage.a.b(new w51(messagesStorage, arrayList2, (byte) 2));
            }
            arrayList.clear();
        }
    }

    public final void n(defpackage.c4d r20, j$.util.concurrent.ConcurrentHashMap r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1a.n(c4d, j$.util.concurrent.ConcurrentHashMap):void");
    }

    public final void o(TLRPC.EncryptedChat encryptedChat) {
        byte[] bArr = new byte[256];
        Utilities.b.nextBytes(bArr);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.K();
        BigInteger valueOf = BigInteger.valueOf(messagesStorage.H);
        BigInteger bigInteger = new BigInteger(1, bArr);
        wi7 messagesStorage2 = getMessagesStorage();
        messagesStorage2.K();
        byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage2.y)).toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr2 = new byte[256];
            System.arraycopy(byteArray, 1, bArr2, 0, 256);
            byteArray = bArr2;
        }
        getSendMessagesHelper().getClass();
        encryptedChat.exchange_id = hba.D();
        encryptedChat.a_or_b = bArr;
        encryptedChat.g_a = byteArray;
        getMessagesStorage().c2(encryptedChat);
        x(encryptedChat, null);
    }

    public final void p(TLRPC.EncryptedChat encryptedChat, fac facVar, long j) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionAbortKey tL_decryptedMessageActionAbortKey = new TLRPC.TL_decryptedMessageActionAbortKey();
            tL_decryptedMessageService.action = tL_decryptedMessageActionAbortKey;
            tL_decryptedMessageActionAbortKey.exchange_id = j;
            facVar = d(encryptedChat, tL_decryptedMessageActionAbortKey);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }

    public final void q(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionAcceptKey tL_decryptedMessageActionAcceptKey = new TLRPC.TL_decryptedMessageActionAcceptKey();
            tL_decryptedMessageService.action = tL_decryptedMessageActionAcceptKey;
            tL_decryptedMessageActionAcceptKey.exchange_id = encryptedChat.exchange_id;
            tL_decryptedMessageActionAcceptKey.key_fingerprint = encryptedChat.future_key_fingerprint;
            tL_decryptedMessageActionAcceptKey.g_b = encryptedChat.g_a_or_b;
            facVar = d(encryptedChat, tL_decryptedMessageActionAcceptKey);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }

    public final void r(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionFlushHistory tL_decryptedMessageActionFlushHistory = new TLRPC.TL_decryptedMessageActionFlushHistory();
            tL_decryptedMessageService.action = tL_decryptedMessageActionFlushHistory;
            facVar = d(encryptedChat, tL_decryptedMessageActionFlushHistory);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }

    public final void s(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionCommitKey tL_decryptedMessageActionCommitKey = new TLRPC.TL_decryptedMessageActionCommitKey();
            tL_decryptedMessageService.action = tL_decryptedMessageActionCommitKey;
            tL_decryptedMessageActionCommitKey.exchange_id = encryptedChat.exchange_id;
            tL_decryptedMessageActionCommitKey.key_fingerprint = encryptedChat.future_key_fingerprint;
            facVar = d(encryptedChat, tL_decryptedMessageActionCommitKey);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }

    public final void t(TLRPC.EncryptedChat encryptedChat, ArrayList arrayList, fac facVar) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionDeleteMessages tL_decryptedMessageActionDeleteMessages = new TLRPC.TL_decryptedMessageActionDeleteMessages();
            tL_decryptedMessageService.action = tL_decryptedMessageActionDeleteMessages;
            tL_decryptedMessageActionDeleteMessages.random_ids = arrayList;
            facVar = d(encryptedChat, tL_decryptedMessageActionDeleteMessages);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }

    public final void u(TLRPC.EncryptedChat encryptedChat, ArrayList arrayList, fac facVar) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionReadMessages tL_decryptedMessageActionReadMessages = new TLRPC.TL_decryptedMessageActionReadMessages();
            tL_decryptedMessageService.action = tL_decryptedMessageActionReadMessages;
            tL_decryptedMessageActionReadMessages.random_ids = arrayList;
            facVar = d(encryptedChat, tL_decryptedMessageActionReadMessages);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }

    public final void v(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionNoop tL_decryptedMessageActionNoop = new TLRPC.TL_decryptedMessageActionNoop();
            tL_decryptedMessageService.action = tL_decryptedMessageActionNoop;
            facVar = d(encryptedChat, tL_decryptedMessageActionNoop);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }

    public final void w(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            Integer valueOf = Integer.valueOf(encryptedChat.id);
            ArrayList arrayList = this.a;
            if (arrayList.contains(valueOf)) {
                return;
            }
            arrayList.add(Integer.valueOf(encryptedChat.id));
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionNotifyLayer tL_decryptedMessageActionNotifyLayer = new TLRPC.TL_decryptedMessageActionNotifyLayer();
                tL_decryptedMessageService.action = tL_decryptedMessageActionNotifyLayer;
                tL_decryptedMessageActionNotifyLayer.layer = 151;
                facVar = d(encryptedChat, tL_decryptedMessageActionNotifyLayer);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void x(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionRequestKey tL_decryptedMessageActionRequestKey = new TLRPC.TL_decryptedMessageActionRequestKey();
            tL_decryptedMessageService.action = tL_decryptedMessageActionRequestKey;
            tL_decryptedMessageActionRequestKey.exchange_id = encryptedChat.exchange_id;
            tL_decryptedMessageActionRequestKey.g_a = encryptedChat.g_a;
            facVar = d(encryptedChat, tL_decryptedMessageActionRequestKey);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }

    public final void y(TLRPC.EncryptedChat encryptedChat, int i, int i2, fac facVar) {
        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
            int i3 = encryptedChat.id;
            SparseArray sparseArray = this.d;
            SparseIntArray sparseIntArray = (SparseIntArray) sparseArray.get(i3);
            if (sparseIntArray != null) {
                if (sparseIntArray.indexOfKey(i) >= 0) {
                    return;
                }
            } else {
                sparseIntArray = new SparseIntArray();
                sparseArray.put(encryptedChat.id, sparseIntArray);
            }
            sparseIntArray.put(i, i2);
            TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
            if (facVar != null) {
                tL_decryptedMessageService.action = facVar.action.encryptedAction;
            } else {
                TLRPC.TL_decryptedMessageActionResend tL_decryptedMessageActionResend = new TLRPC.TL_decryptedMessageActionResend();
                tL_decryptedMessageService.action = tL_decryptedMessageActionResend;
                tL_decryptedMessageActionResend.start_seq_no = i;
                tL_decryptedMessageActionResend.end_seq_no = i2;
                facVar = d(encryptedChat, tL_decryptedMessageActionResend);
            }
            fac facVar2 = facVar;
            tL_decryptedMessageService.random_id = facVar2.random_id;
            j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
        }
    }

    public final void z(TLRPC.EncryptedChat encryptedChat, fac facVar) {
        if (!(encryptedChat instanceof TLRPC.TL_encryptedChat)) {
            return;
        }
        TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
        if (facVar != null) {
            tL_decryptedMessageService.action = facVar.action.encryptedAction;
        } else {
            TLRPC.TL_decryptedMessageActionSetMessageTTL tL_decryptedMessageActionSetMessageTTL = new TLRPC.TL_decryptedMessageActionSetMessageTTL();
            tL_decryptedMessageService.action = tL_decryptedMessageActionSetMessageTTL;
            tL_decryptedMessageActionSetMessageTTL.ttl_seconds = encryptedChat.ttl;
            facVar = d(encryptedChat, tL_decryptedMessageActionSetMessageTTL);
            z77 z77Var = new z77(this.currentAccount, facVar, false, false);
            z77Var.k.send_state = 1;
            z77Var.Y1 = true;
            getMessagesController().E5(0, facVar.dialog_id, zo6.t(z77Var));
            getNotificationCenter().k(ws7.r, new Object[0]);
        }
        fac facVar2 = facVar;
        tL_decryptedMessageService.random_id = facVar2.random_id;
        j(tL_decryptedMessageService, facVar2, encryptedChat, null, null, null);
    }
}
