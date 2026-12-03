package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d05 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public d05(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants;
        ah7 ah7Var = (ah7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        g14 g14Var = (g14) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants2 = (TLRPC.TL_channels_channelParticipants) tLObject;
            ah7Var.k4(tL_channels_channelParticipants2.users, false);
            ah7Var.d4(tL_channels_channelParticipants2.chats, false);
            ah7Var.getMessagesStorage().o1(tL_channels_channelParticipants2.users, tL_channels_channelParticipants2.chats, true, true);
            pj7 messagesStorage = ah7Var.getMessagesStorage();
            messagesStorage.a.b(new xi7(messagesStorage, l.longValue(), tL_channels_channelParticipants2.participants, (byte) 6));
            ah7Var.q1.add(l);
        }
        ah7Var.p1.remove(l);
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
        pj7 pj7Var = (pj7) this.b;
        bm6 bm6Var = (bm6) this.f;
        pj7Var.getMessagesController().k4((ArrayList) this.c, true);
        pj7Var.getMessagesController().d4((ArrayList) this.d, true);
        pj7Var.getMessagesController().h4((ArrayList) this.e);
        for (int i = 0; i < bm6Var.m(); i++) {
            long j2 = bm6Var.j(i);
            lj7 lj7Var = (lj7) bm6Var.n(i);
            if (!pj7Var.getMessagesController().v2(j2) && !pj7Var.u0(8, j2) && !pj7Var.getMessagesController().C2(j2)) {
                j = j2;
            } else {
                ah7 messagesController = pj7Var.getMessagesController();
                j = j2;
                pj7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new lg2(messagesStorage, j, new ee7(messagesController, j), (byte) 5));
            }
            int i2 = lj7Var.a;
            pj7Var.getMessagesController().r3(j, i2, i2, lj7Var.b, false, 0L, lj7Var.c, true, 0);
        }
    }

    private final void c() {
        ((pj7) this.b).X1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (bm6) this.e, (LongSparseIntArray) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d05.run():void");
    }

    public d05(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public d05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public d05(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
