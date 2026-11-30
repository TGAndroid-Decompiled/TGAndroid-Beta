package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qx4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qx4(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants;
        ce7 ce7Var = (ce7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        lz3 lz3Var = (lz3) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants2 = (TLRPC.TL_channels_channelParticipants) tLObject;
            ce7Var.j4(tL_channels_channelParticipants2.users, false);
            ce7Var.c4(tL_channels_channelParticipants2.chats, false);
            ce7Var.getMessagesStorage().n1(tL_channels_channelParticipants2.users, tL_channels_channelParticipants2.chats, true, true);
            rg7 messagesStorage = ce7Var.getMessagesStorage();
            messagesStorage.a.c(new ag7(messagesStorage, l.longValue(), tL_channels_channelParticipants2.participants, (byte) 6));
            ce7Var.o1.add(l);
        }
        ce7Var.n1.remove(l);
        if (lz3Var != null) {
            if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            } else {
                tL_channels_channelParticipants = null;
            }
            lz3Var.a(tL_channels_channelParticipants);
        }
    }

    private final void b() {
        long j;
        rg7 rg7Var = (rg7) this.b;
        ej6 ej6Var = (ej6) this.f;
        rg7Var.getMessagesController().j4((ArrayList) this.c, true);
        rg7Var.getMessagesController().c4((ArrayList) this.d, true);
        rg7Var.getMessagesController().g4((ArrayList) this.e);
        for (int i = 0; i < ej6Var.m(); i++) {
            long j2 = ej6Var.j(i);
            ng7 ng7Var = (ng7) ej6Var.n(i);
            if (!rg7Var.getMessagesController().v2(j2) && !rg7Var.u0(8, j2) && !rg7Var.getMessagesController().C2(j2)) {
                j = j2;
            } else {
                ce7 messagesController = rg7Var.getMessagesController();
                j = j2;
                rg7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new df2(messagesStorage, j, new fb7(messagesController, j), (byte) 5));
            }
            int i2 = ng7Var.a;
            rg7Var.getMessagesController().r3(j, i2, i2, ng7Var.b, false, 0L, ng7Var.c, true, 0);
        }
    }

    private final void c() {
        ((rg7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (ej6) this.e, (LongSparseIntArray) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx4.run():void");
    }

    public qx4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public qx4(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public qx4(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
