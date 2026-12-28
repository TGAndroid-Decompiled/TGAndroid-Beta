package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class s76 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Serializable n;
    public final Object r;
    public final Object s;
    public final Object w;
    public final Object x;

    public s76(sy6 sy6Var, vne vneVar, xo6 xo6Var, AtomicInteger atomicInteger, Runnable runnable, int i, wne wneVar, xo6 xo6Var2, xo6 xo6Var3, boolean z, long j) {
        this.e = sy6Var;
        this.f = vneVar;
        this.h = xo6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = wneVar;
        this.w = xo6Var2;
        this.x = xo6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s76.run():void");
    }

    public s76(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, tub tubVar, zm3 zm3Var, qzc qzcVar, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = tubVar;
        this.w = zm3Var;
        this.x = qzcVar;
        this.d = j;
        this.n = str3;
    }
}
