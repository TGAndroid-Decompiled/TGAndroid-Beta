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
public final class no8 implements pqc {
    public yu5 a;
    public hs4 b;
    public long c;
    public int d;
    public Executor e;
    public final ro8 f;

    public no8(ro8 ro8Var, Context context) {
        this.f = ro8Var;
        nmc.O(context);
        wu5 wu5Var = yu5.b;
        this.a = ii9.e;
        this.e = ro8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        k7f.p(false);
        throw null;
    }

    @Override
    public final void c(float f) {
        ro8 ro8Var = this.f;
        ro8Var.i.c(f);
        ro8Var.e.c(f);
    }

    @Override
    public final void d(Surface surface, iwa iwaVar) {
        ro8 ro8Var = this.f;
        Pair pair = ro8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((iwa) ro8Var.l.second).equals(iwaVar)) {
            return;
        }
        ro8Var.l = Pair.create(surface, iwaVar);
        int i = iwaVar.a;
    }

    @Override
    public final void e() {
        ro8 ro8Var = this.f;
        if (ro8Var.d) {
            ro8Var.e.e();
        }
    }

    @Override
    public final void f() {
        ro8 ro8Var = this.f;
        if (ro8Var.d) {
            ro8Var.e.f();
        }
    }

    @Override
    public final void g(hs4 hs4Var, long j, int i, List list) {
        k7f.p(false);
        this.a = yu5.q(list);
        this.b = hs4Var;
        gs4 a = hs4Var.a();
        no2 no2Var = hs4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        a.K = no2Var;
        new hs4(a);
        throw null;
    }

    @Override
    public final void h(long j) {
        this.c = j;
    }

    @Override
    public final void i() {
        ro8 ro8Var = this.f;
        if (ro8Var.o >= -9223372036854775807L) {
            ro8Var.e.i();
        }
    }

    @Override
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override
    public final void k() {
        int i = iwa.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean l(long j, qt6 qt6Var) {
        long j2;
        long j3;
        int i;
        k7f.p(false);
        long j4 = j + this.c;
        ro8 ro8Var = this.f;
        epc epcVar = ro8Var.i;
        if (epcVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * epcVar.c) + epcVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = ro8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                tt6 tt6Var = qt6Var.c;
                bt6 bt6Var = qt6Var.a;
                int i2 = qt6Var.b;
                Trace.beginSection("dropVideoBuffer");
                bt6Var.k(i2);
                Trace.endSection();
                tt6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = ro8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean m(hs4 hs4Var) {
        boolean z;
        boolean z2;
        ro8 ro8Var = this.f;
        boolean z3 = true;
        if (ro8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        no2 no2Var = hs4Var.L;
        if (no2Var == null || !no2Var.d()) {
            no2Var = no2.h;
        }
        int i = no2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && aze.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        wqb wqbVar = ro8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        ro8Var.k = wqbVar.a(myLooper, null);
                        ro8Var.b.a();
                        throw null;
                    }
                }
            } catch (x35 e) {
                throw new oqc(e, hs4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !aze.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = aze.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            jqd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            no2 no2Var2 = no2.h;
        } else if (i == 2 || i == 10) {
            no2 no2Var3 = no2.h;
        }
        wqb wqbVar2 = ro8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        ro8Var.k = wqbVar2.a(myLooper2, null);
        ro8Var.b.a();
        throw null;
    }

    @Override
    public final void n(boolean z) {
        ir irVar;
        ro8 ro8Var = this.f;
        lg3 lg3Var = ro8Var.e;
        if (ro8Var.n == 1) {
            ro8Var.m++;
            lg3Var.n(z);
            while (true) {
                int s = ro8Var.j.s();
                irVar = ro8Var.j;
                if (s <= 1) {
                    break;
                }
                irVar.l();
            }
            if (irVar.s() != 1) {
                ro8Var.o = -9223372036854775807L;
                yqb yqbVar = ro8Var.k;
                yqbVar.getClass();
                yqbVar.e(new gl8(ro8Var, (byte) 10));
                return;
            }
            ((qo8) ro8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void o(List list) {
        if (!this.a.equals(list)) {
            this.a = yu5.q(list);
            hs4 hs4Var = this.b;
            if (hs4Var == null) {
                return;
            }
            gs4 a = hs4Var.a();
            no2 no2Var = hs4Var.L;
            if (no2Var == null || !no2Var.d()) {
                no2Var = no2.h;
            }
            a.K = no2Var;
            new hs4(a);
            throw null;
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.f.e.p(j + this.c, j2);
    }

    @Override
    public final void q(boolean z) {
        ro8 ro8Var = this.f;
        if (ro8Var.d) {
            ro8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void release() {
        ro8 ro8Var = this.f;
        if (ro8Var.n == 2) {
            return;
        }
        yqb yqbVar = ro8Var.k;
        if (yqbVar != null) {
            yqbVar.f();
        }
        ro8Var.l = null;
        ro8Var.n = (byte) 2;
    }

    @Override
    public final void s(bpc bpcVar) {
        this.f.e.k = bpcVar;
    }

    @Override
    public final void u(pd3 pd3Var) {
        this.e = lr3.a;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        ro8 ro8Var = this.f;
        if (ro8Var.j.s() == 0) {
            ro8Var.e.w();
            return;
        }
        ir irVar = new ir();
        if (ro8Var.j.s() <= 0) {
            ro8Var.j = irVar;
        } else {
            ((qo8) ro8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void t() {
    }
}
