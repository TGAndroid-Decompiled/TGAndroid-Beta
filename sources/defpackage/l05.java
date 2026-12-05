package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l05 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public l05(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants;
        kh7 kh7Var = (kh7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        g14 g14Var = (g14) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants2 = (TLRPC.TL_channels_channelParticipants) tLObject;
            kh7Var.k4(tL_channels_channelParticipants2.users, false);
            kh7Var.d4(tL_channels_channelParticipants2.chats, false);
            kh7Var.getMessagesStorage().o1(tL_channels_channelParticipants2.users, tL_channels_channelParticipants2.chats, true, true);
            ak7 messagesStorage = kh7Var.getMessagesStorage();
            messagesStorage.a.b(new hj7(messagesStorage, l.longValue(), tL_channels_channelParticipants2.participants, (byte) 6));
            kh7Var.q1.add(l);
        }
        kh7Var.p1.remove(l);
        if (g14Var != null) {
            if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            } else {
                tL_channels_channelParticipants = null;
            }
            g14Var.a(tL_channels_channelParticipants);
        }
    }

    private final void b() {
        long j;
        ak7 ak7Var = (ak7) this.b;
        lm6 lm6Var = (lm6) this.f;
        ak7Var.getMessagesController().k4((ArrayList) this.c, true);
        ak7Var.getMessagesController().d4((ArrayList) this.d, true);
        ak7Var.getMessagesController().h4((ArrayList) this.e);
        for (int i = 0; i < lm6Var.m(); i++) {
            long j2 = lm6Var.j(i);
            wj7 wj7Var = (wj7) lm6Var.n(i);
            if (!ak7Var.getMessagesController().v2(j2) && !ak7Var.u0(8, j2) && !ak7Var.getMessagesController().C2(j2)) {
                j = j2;
            } else {
                kh7 messagesController = ak7Var.getMessagesController();
                j = j2;
                ak7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new kg2(messagesStorage, j, new pe7(messagesController, j), (byte) 5));
            }
            int i2 = wj7Var.a;
            ak7Var.getMessagesController().r3(j, i2, i2, wj7Var.b, false, 0L, wj7Var.c, true, 0);
        }
    }

    private final void c() {
        ((ak7) this.b).X1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (lm6) this.e, (LongSparseIntArray) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l05.run():void");
    }

    public l05(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public l05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public l05(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
