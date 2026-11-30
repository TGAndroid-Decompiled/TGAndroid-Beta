package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ly4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ly4(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants;
        ef7 ef7Var = (ef7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        oz3 oz3Var = (oz3) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants2 = (TLRPC.TL_channels_channelParticipants) tLObject;
            ef7Var.j4(tL_channels_channelParticipants2.users, false);
            ef7Var.c4(tL_channels_channelParticipants2.chats, false);
            ef7Var.getMessagesStorage().n1(tL_channels_channelParticipants2.users, tL_channels_channelParticipants2.chats, true, true);
            uh7 messagesStorage = ef7Var.getMessagesStorage();
            messagesStorage.a.c(new dh7(messagesStorage, l.longValue(), tL_channels_channelParticipants2.participants, (byte) 6));
            ef7Var.o1.add(l);
        }
        ef7Var.n1.remove(l);
        if (oz3Var != null) {
            if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            } else {
                tL_channels_channelParticipants = null;
            }
            oz3Var.a(tL_channels_channelParticipants);
        }
    }

    private final void b() {
        long j;
        uh7 uh7Var = (uh7) this.b;
        ik6 ik6Var = (ik6) this.f;
        uh7Var.getMessagesController().j4((ArrayList) this.c, true);
        uh7Var.getMessagesController().c4((ArrayList) this.d, true);
        uh7Var.getMessagesController().g4((ArrayList) this.e);
        for (int i = 0; i < ik6Var.m(); i++) {
            long j2 = ik6Var.j(i);
            qh7 qh7Var = (qh7) ik6Var.n(i);
            if (!uh7Var.getMessagesController().v2(j2) && !uh7Var.u0(8, j2) && !uh7Var.getMessagesController().C2(j2)) {
                j = j2;
            } else {
                ef7 messagesController = uh7Var.getMessagesController();
                j = j2;
                uh7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new ef2(messagesStorage, j, new hc7(messagesController, j), (byte) 5));
            }
            int i2 = qh7Var.a;
            uh7Var.getMessagesController().r3(j, i2, i2, qh7Var.b, false, 0L, qh7Var.c, true, 0);
        }
    }

    private final void c() {
        ((uh7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (ik6) this.e, (LongSparseIntArray) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly4.run():void");
    }

    public ly4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ly4(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public ly4(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
