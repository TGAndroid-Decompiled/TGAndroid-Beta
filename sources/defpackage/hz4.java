package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hz4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hz4(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants;
        fg7 fg7Var = (fg7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        k04 k04Var = (k04) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants2 = (TLRPC.TL_channels_channelParticipants) tLObject;
            fg7Var.j4(tL_channels_channelParticipants2.users, false);
            fg7Var.c4(tL_channels_channelParticipants2.chats, false);
            fg7Var.getMessagesStorage().n1(tL_channels_channelParticipants2.users, tL_channels_channelParticipants2.chats, true, true);
            vi7 messagesStorage = fg7Var.getMessagesStorage();
            messagesStorage.a.c(new di7(messagesStorage, l.longValue(), tL_channels_channelParticipants2.participants, (byte) 6));
            fg7Var.o1.add(l);
        }
        fg7Var.n1.remove(l);
        if (k04Var != null) {
            if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            } else {
                tL_channels_channelParticipants = null;
            }
            k04Var.a(tL_channels_channelParticipants);
        }
    }

    private final void b() {
        long j;
        vi7 vi7Var = (vi7) this.b;
        fl6 fl6Var = (fl6) this.f;
        vi7Var.getMessagesController().j4((ArrayList) this.c, true);
        vi7Var.getMessagesController().c4((ArrayList) this.d, true);
        vi7Var.getMessagesController().g4((ArrayList) this.e);
        for (int i = 0; i < fl6Var.m(); i++) {
            long j2 = fl6Var.j(i);
            ri7 ri7Var = (ri7) fl6Var.n(i);
            if (!vi7Var.getMessagesController().v2(j2) && !vi7Var.u0(8, j2) && !vi7Var.getMessagesController().C2(j2)) {
                j = j2;
            } else {
                fg7 messagesController = vi7Var.getMessagesController();
                j = j2;
                vi7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new xf2(messagesStorage, j, new id7(messagesController, j), (byte) 5));
            }
            int i2 = ri7Var.a;
            vi7Var.getMessagesController().r3(j, i2, i2, ri7Var.b, false, 0L, ri7Var.c, true, 0);
        }
    }

    private final void c() {
        ((vi7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (fl6) this.e, (LongSparseIntArray) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz4.run():void");
    }

    public hz4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public hz4(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public hz4(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
