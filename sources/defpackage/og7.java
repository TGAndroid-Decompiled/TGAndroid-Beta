package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;
public final class og7 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public og7(g16 g16Var, int i, long j, long j2, g16 g16Var2, yv1 yv1Var, wie wieVar) {
        this.e = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = g16Var2;
        this.h = yv1Var;
        this.n = wieVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og7.run():void");
    }

    public og7(gj7 gj7Var, bid bidVar, long j, tub tubVar, xo6 xo6Var, int i, long j2) {
        this.e = gj7Var;
        this.f = bidVar;
        this.c = j;
        this.h = tubVar;
        this.n = xo6Var;
        this.b = i;
        this.d = j2;
    }

    public og7(vfa vfaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, xa7 xa7Var) {
        this.e = vfaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = xa7Var;
    }

    public og7(zfb zfbVar, sfb sfbVar, ev2 ev2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = zfbVar;
        this.f = sfbVar;
        this.h = ev2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public og7(WearReplyReceiver wearReplyReceiver, j5 j5Var, tub tubVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = j5Var;
        this.h = tubVar;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public og7(WearReplyReceiver wearReplyReceiver, j5 j5Var, qzc qzcVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = j5Var;
        this.f = qzcVar;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
