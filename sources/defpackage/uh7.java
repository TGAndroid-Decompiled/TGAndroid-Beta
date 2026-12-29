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

    public uh7(h16 h16Var, int i, long j, long j2, h16 h16Var2, yv1 yv1Var, ule uleVar) {
        this.e = h16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = h16Var2;
        this.h = yv1Var;
        this.n = uleVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh7.run():void");
    }

    public uh7(mk7 mk7Var, vkd vkdVar, long j, bxb bxbVar, sp6 sp6Var, int i, long j2) {
        this.e = mk7Var;
        this.f = vkdVar;
        this.c = j;
        this.h = bxbVar;
        this.n = sp6Var;
        this.b = i;
        this.d = j2;
    }

    public uh7(oha ohaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, dc7 dc7Var) {
        this.e = ohaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = dc7Var;
    }

    public uh7(uhb uhbVar, mhb mhbVar, fv2 fv2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = uhbVar;
        this.f = mhbVar;
        this.h = fv2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public uh7(WearReplyReceiver wearReplyReceiver, j5 j5Var, bxb bxbVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = j5Var;
        this.h = bxbVar;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public uh7(WearReplyReceiver wearReplyReceiver, j5 j5Var, k2d k2dVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = j5Var;
        this.f = k2dVar;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
