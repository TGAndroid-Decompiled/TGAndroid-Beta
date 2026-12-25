package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class ck3 implements z1d {
    public final tzc a;
    public final uzc b;
    public final zzc c;
    public final ArrayDeque d;
    public final ts4 e;
    public Surface f;
    public gx4 g;
    public long h;
    public w1d i;
    public Executor j;
    public izc k;

    public ck3(tzc tzcVar, uzc uzcVar, yzb yzbVar) {
        this.a = tzcVar;
        this.b = uzcVar;
        tzcVar.k = yzbVar;
        ts4 ts4Var = new ts4(new uq2(tzcVar, (byte) 22));
        this.e = ts4Var;
        this.c = new zzc(new la7(this), tzcVar, uzcVar, ts4Var);
        this.d = new ArrayDeque();
        this.g = new gx4(new fx4());
        this.h = -9223372036854775807L;
        this.i = w1d.F;
        this.j = new oc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final Surface a() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void b() {
        zzc zzcVar = this.c;
        long j = zzcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            zzcVar.i = Long.MIN_VALUE;
            zzcVar.j = Long.MIN_VALUE;
        }
        zzcVar.k = j;
    }

    @Override
    public final boolean c() {
        zzc zzcVar = this.c;
        long j = zzcVar.k;
        if (j != -9223372036854775807L && zzcVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(float f) {
        this.a.g(f);
    }

    @Override
    public final void f(Surface surface, e5b e5bVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final boolean g(long j, x1d x1dVar) {
        this.d.add(x1dVar);
        zzc zzcVar = this.c;
        zzcVar.f.b(j);
        zzcVar.i = j;
        zzcVar.k = -9223372036854775807L;
        this.j.execute(new hg3(this, (byte) 5));
        return true;
    }

    @Override
    public final void h() {
        this.b.b();
        tzc tzcVar = this.a;
        tzcVar.d = false;
        tzcVar.h = -9223372036854775807L;
        yzc yzcVar = tzcVar.b;
        yzcVar.d = false;
        vzc vzcVar = yzcVar.c;
        if (vzcVar != null) {
            vzcVar.b();
        }
        yzcVar.a();
    }

    @Override
    public final void i() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void j(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void k(int i) {
        yzc yzcVar = this.a.b;
        if (yzcVar.i == i) {
            return;
        }
        yzcVar.i = i;
        yzcVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(gx4 gx4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            tzc tzcVar = this.a;
            tzcVar.b.b();
            tzcVar.f = -9223372036854775807L;
            tzcVar.e = Math.min(tzcVar.e, 1);
            tzcVar.h = -9223372036854775807L;
            tzcVar.m = false;
        }
        this.b.b();
        zzc zzcVar = this.c;
        js jsVar = zzcVar.d;
        q25 q25Var = zzcVar.f;
        q25Var.a = 0;
        q25Var.b = -1;
        q25Var.c = 0;
        zzcVar.i = -9223372036854775807L;
        zzcVar.j = -9223372036854775807L;
        zzcVar.k = -9223372036854775807L;
        js jsVar2 = zzcVar.e;
        if (jsVar2.u() > 0) {
            if (jsVar2.u() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tjf.f(z2);
            while (jsVar2.u() > 1) {
                jsVar2.m();
            }
            Object m = jsVar2.m();
            m.getClass();
            zzcVar.m = ((Long) m).longValue();
        }
        if (jsVar.u() > 0) {
            if (jsVar.u() > 0) {
                z3 = true;
            }
            tjf.f(z3);
            while (jsVar.u() > 1) {
                jsVar.m();
            }
            Object m2 = jsVar.m();
            m2.getClass();
            jsVar.b(0L, (a2d) m2);
        }
        this.d.clear();
    }

    @Override
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (hd4 e) {
            throw new y1d(e, this.g);
        }
    }

    @Override
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override
    public final void s(izc izcVar) {
        this.k = izcVar;
    }

    @Override
    public final void t(ci3 ci3Var) {
        this.i = ci3Var;
        this.j = gv3.a;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(int i, long j, gx4 gx4Var, List list) {
        long j2;
        long j3;
        tjf.q(list.isEmpty());
        int i2 = gx4Var.A;
        int i3 = gx4Var.B;
        gx4 gx4Var2 = this.g;
        int i4 = gx4Var2.A;
        zzc zzcVar = this.c;
        if (i2 != i4 || i3 != gx4Var2.B) {
            js jsVar = zzcVar.d;
            long j4 = zzcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            jsVar.b(j2, new a2d(i2, i3));
        }
        float f = gx4Var.F;
        if (f != this.g.F) {
            ts4 ts4Var = this.e;
            ts4Var.f = f;
            ts4Var.a.c();
            ts4Var.b.c();
            ts4Var.c = false;
            ts4Var.d = -9223372036854775807L;
            ts4Var.e = 0;
            ts4Var.c();
        }
        this.g = gx4Var;
        if (j != this.h) {
            if (zzcVar.f.c == 0) {
                zzcVar.b.e(i);
                zzcVar.m = j;
            } else {
                js jsVar2 = zzcVar.e;
                long j5 = zzcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                jsVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void w() {
        tzc tzcVar = this.a;
        if (tzcVar.e == 0) {
            tzcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
