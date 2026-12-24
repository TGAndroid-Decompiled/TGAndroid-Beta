package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class uh7 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public uh7(g16 g16Var, int i, long j, long j2, g16 g16Var2, zv1 zv1Var, k0c k0cVar) {
        this.e = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = g16Var2;
        this.h = zv1Var;
        this.n = k0cVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh7.run():void");
    }

    public uh7(pk7 pk7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, kp6 kp6Var, int i, long j2) {
        this.e = pk7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = kp6Var;
        this.b = i;
        this.d = j2;
    }

    public uh7(pia piaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, fc7 fc7Var) {
        this.e = piaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = fc7Var;
    }

    public uh7(wjb wjbVar, pjb pjbVar, sv2 sv2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = wjbVar;
        this.f = pjbVar;
        this.h = sv2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public uh7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public uh7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
