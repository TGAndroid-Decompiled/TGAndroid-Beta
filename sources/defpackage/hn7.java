package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class hn7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public hn7(d76 d76Var, int i, long j, long j2, d76 d76Var2, wx1 wx1Var, z6c z6cVar) {
        this.e = d76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = d76Var2;
        this.h = wx1Var;
        this.n = z6cVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn7.run():void");
    }

    public hn7(cq7 cq7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, jv6 jv6Var, int i, long j2) {
        this.e = cq7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = jv6Var;
        this.b = i;
        this.d = j2;
    }

    public hn7(epa epaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, qh7 qh7Var) {
        this.e = epaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = qh7Var;
    }

    public hn7(rqb rqbVar, kqb kqbVar, by2 by2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = rqbVar;
        this.f = kqbVar;
        this.h = by2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public hn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public hn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
