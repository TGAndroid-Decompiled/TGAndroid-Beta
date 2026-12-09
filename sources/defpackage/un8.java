package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
public final class un8 implements yoc {
    public cu5 a;
    public ur4 b;
    public long c;
    public int d;
    public Executor e;
    public final yn8 f;

    public un8(yn8 yn8Var, Context context) {
        this.f = yn8Var;
        wkc.O(context);
        au5 au5Var = cu5.b;
        this.a = mh9.e;
        this.e = yn8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        p5f.p(false);
        throw null;
    }

    @Override
    public final void c(Surface surface, dva dvaVar) {
        yn8 yn8Var = this.f;
        Pair pair = yn8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((dva) yn8Var.l.second).equals(dvaVar)) {
            return;
        }
        yn8Var.l = Pair.create(surface, dvaVar);
        int i = dvaVar.a;
    }

    @Override
    public final void d(float f) {
        yn8 yn8Var = this.f;
        yn8Var.i.c(f);
        yn8Var.e.d(f);
    }

    @Override
    public final void e() {
        yn8 yn8Var = this.f;
        if (yn8Var.d) {
            yn8Var.e.e();
        }
    }

    @Override
    public final void f(tm4 tm4Var) {
        this.e = wq3.a;
    }

    @Override
    public final void g() {
        yn8 yn8Var = this.f;
        if (yn8Var.d) {
            yn8Var.e.g();
        }
    }

    @Override
    public final void h(ur4 ur4Var, long j, int i, List list) {
        p5f.p(false);
        this.a = cu5.q(list);
        this.b = ur4Var;
        tr4 a = ur4Var.a();
        bo2 bo2Var = ur4Var.L;
        if (bo2Var == null || !bo2Var.d()) {
            bo2Var = bo2.h;
        }
        a.K = bo2Var;
        new ur4(a);
        throw null;
    }

    @Override
    public final void i(long j) {
        this.c = j;
    }

    @Override
    public final void j() {
        yn8 yn8Var = this.f;
        if (yn8Var.o >= -9223372036854775807L) {
            yn8Var.e.j();
        }
    }

    @Override
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override
    public final void l() {
        int i = dva.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean m(long j, us6 us6Var) {
        long j2;
        long j3;
        int i;
        p5f.p(false);
        long j4 = j + this.c;
        yn8 yn8Var = this.f;
        onc oncVar = yn8Var.i;
        if (oncVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * oncVar.c) + oncVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = yn8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                xs6 xs6Var = us6Var.c;
                fs6 fs6Var = us6Var.a;
                int i2 = us6Var.b;
                Trace.beginSection("dropVideoBuffer");
                fs6Var.d(i2);
                Trace.endSection();
                xs6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = yn8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean n(ur4 ur4Var) {
        boolean z;
        boolean z2;
        yn8 yn8Var = this.f;
        boolean z3 = true;
        if (yn8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        bo2 bo2Var = ur4Var.L;
        if (bo2Var == null || !bo2Var.d()) {
            bo2Var = bo2.h;
        }
        int i = bo2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && cxe.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        ipb ipbVar = yn8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        yn8Var.k = ipbVar.a(myLooper, null);
                        yn8Var.b.a();
                        throw null;
                    }
                }
            } catch (j35 e) {
                throw new xoc(e, ur4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !cxe.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = cxe.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            ood.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            bo2 bo2Var2 = bo2.h;
        } else if (i == 2 || i == 10) {
            bo2 bo2Var3 = bo2.h;
        }
        ipb ipbVar2 = yn8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        yn8Var.k = ipbVar2.a(myLooper2, null);
        yn8Var.b.a();
        throw null;
    }

    @Override
    public final void o(boolean z) {
        hr hrVar;
        yn8 yn8Var = this.f;
        zf3 zf3Var = yn8Var.e;
        if (yn8Var.n == 1) {
            yn8Var.m++;
            zf3Var.o(z);
            while (true) {
                int s = yn8Var.j.s();
                hrVar = yn8Var.j;
                if (s <= 1) {
                    break;
                }
                hrVar.l();
            }
            if (hrVar.s() != 1) {
                yn8Var.o = -9223372036854775807L;
                kpb kpbVar = yn8Var.k;
                kpbVar.getClass();
                kpbVar.e(new mk8(yn8Var, (byte) 10));
                return;
            }
            ((xn8) yn8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void p(List list) {
        if (!this.a.equals(list)) {
            this.a = cu5.q(list);
            ur4 ur4Var = this.b;
            if (ur4Var == null) {
                return;
            }
            tr4 a = ur4Var.a();
            bo2 bo2Var = ur4Var.L;
            if (bo2Var == null || !bo2Var.d()) {
                bo2Var = bo2.h;
            }
            a.K = bo2Var;
            new ur4(a);
            throw null;
        }
    }

    @Override
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override
    public final void r(boolean z) {
        yn8 yn8Var = this.f;
        if (yn8Var.d) {
            yn8Var.e.r(z);
        }
    }

    @Override
    public final void release() {
        yn8 yn8Var = this.f;
        if (yn8Var.n == 2) {
            return;
        }
        kpb kpbVar = yn8Var.k;
        if (kpbVar != null) {
            kpbVar.f();
        }
        yn8Var.l = null;
        yn8Var.n = (byte) 2;
    }

    @Override
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void t(lnc lncVar) {
        this.f.e.k = lncVar;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        yn8 yn8Var = this.f;
        if (yn8Var.j.s() == 0) {
            yn8Var.e.w();
            return;
        }
        hr hrVar = new hr();
        if (yn8Var.j.s() <= 0) {
            yn8Var.j = hrVar;
        } else {
            ((xn8) yn8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void u() {
    }
}
