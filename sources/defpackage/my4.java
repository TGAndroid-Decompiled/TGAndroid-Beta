package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class my4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public my4(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants;
        ye7 ye7Var = (ye7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        h04 h04Var = (h04) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants2 = (TLRPC.TL_channels_channelParticipants) tLObject;
            ye7Var.k4(tL_channels_channelParticipants2.users, false);
            ye7Var.d4(tL_channels_channelParticipants2.chats, false);
            ye7Var.getMessagesStorage().n1(tL_channels_channelParticipants2.users, tL_channels_channelParticipants2.chats, true, true);
            nh7 messagesStorage = ye7Var.getMessagesStorage();
            messagesStorage.a.c(new wg7(messagesStorage, l.longValue(), tL_channels_channelParticipants2.participants, (byte) 6));
            ye7Var.o1.add(l);
        }
        ye7Var.n1.remove(l);
        if (h04Var != null) {
            if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            } else {
                tL_channels_channelParticipants = null;
            }
            h04Var.a(tL_channels_channelParticipants);
        }
    }

    private final void b() {
        long j;
        nh7 nh7Var = (nh7) this.b;
        zj6 zj6Var = (zj6) this.f;
        nh7Var.getMessagesController().k4((ArrayList) this.c, true);
        nh7Var.getMessagesController().d4((ArrayList) this.d, true);
        nh7Var.getMessagesController().h4((ArrayList) this.e);
        for (int i = 0; i < zj6Var.m(); i++) {
            long j2 = zj6Var.j(i);
            jh7 jh7Var = (jh7) zj6Var.n(i);
            if (!nh7Var.getMessagesController().w2(j2) && !nh7Var.u0(8, j2) && !nh7Var.getMessagesController().D2(j2)) {
                j = j2;
            } else {
                ye7 messagesController = nh7Var.getMessagesController();
                j = j2;
                nh7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new ag2(messagesStorage, j, new cc7(messagesController, j), (byte) 5));
            }
            int i2 = jh7Var.a;
            nh7Var.getMessagesController().s3(j, i2, i2, jh7Var.b, false, 0L, jh7Var.c, true, 0);
        }
    }

    private final void c() {
        ((nh7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (zj6) this.e, (LongSparseIntArray) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my4.run():void");
    }

    public my4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public my4(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public my4(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
