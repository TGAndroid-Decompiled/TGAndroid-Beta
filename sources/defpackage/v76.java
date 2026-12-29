package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class v76 implements Runnable {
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

    public v76(zz6 zz6Var, wqe wqeVar, sp6 sp6Var, AtomicInteger atomicInteger, Runnable runnable, int i, xqe xqeVar, sp6 sp6Var2, sp6 sp6Var3, boolean z, long j) {
        this.e = zz6Var;
        this.f = wqeVar;
        this.h = sp6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = xqeVar;
        this.w = sp6Var2;
        this.x = sp6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v76.run():void");
    }

    public v76(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, bxb bxbVar, an3 an3Var, k2d k2dVar, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = bxbVar;
        this.w = an3Var;
        this.x = k2dVar;
        this.d = j;
        this.n = str3;
    }
}
