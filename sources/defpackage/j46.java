package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.ui.LaunchActivity;
public final class j46 implements Runnable {
    public final byte a = 1;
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

    public j46(cw6 cw6Var, tze tzeVar, bm6 bm6Var, AtomicInteger atomicInteger, Runnable runnable, int i, uze uzeVar, bm6 bm6Var2, bm6 bm6Var3, boolean z, long j) {
        this.e = cw6Var;
        this.f = tzeVar;
        this.h = bm6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = uzeVar;
        this.w = bm6Var2;
        this.x = bm6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j46.run():void");
    }

    public j46(LaunchActivity launchActivity, String str, jqb jqbVar, boolean z, String str2, int i, iqb iqbVar, jl3 jl3Var, s8d s8dVar, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = jqbVar;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = iqbVar;
        this.w = jl3Var;
        this.x = s8dVar;
        this.d = j;
        this.n = str3;
    }
}
