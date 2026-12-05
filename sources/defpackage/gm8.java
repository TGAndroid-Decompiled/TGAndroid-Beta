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
public final class gm8 implements xnc {
    public rs5 a;
    public mr4 b;
    public long c;
    public int d;
    public Executor e;
    public final km8 f;

    public gm8(km8 km8Var, Context context) {
        this.f = km8Var;
        wjc.O(context);
        ps5 ps5Var = rs5.b;
        this.a = yf9.e;
        this.e = km8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(or3 or3Var) {
        this.e = oq3.a;
    }

    @Override
    public final Surface c() {
        q4f.p(false);
        throw null;
    }

    @Override
    public final void d(Surface surface, tta ttaVar) {
        km8 km8Var = this.f;
        Pair pair = km8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((tta) km8Var.l.second).equals(ttaVar)) {
            return;
        }
        km8Var.l = Pair.create(surface, ttaVar);
        int i = ttaVar.a;
    }

    @Override
    public final void e(float f) {
        km8 km8Var = this.f;
        km8Var.i.c(f);
        km8Var.e.e(f);
    }

    @Override
    public final void f() {
        km8 km8Var = this.f;
        if (km8Var.d) {
            km8Var.e.f();
        }
    }

    @Override
    public final void g() {
        km8 km8Var = this.f;
        if (km8Var.d) {
            km8Var.e.g();
        }
    }

    @Override
    public final void h(mr4 mr4Var, long j, int i, List list) {
        q4f.p(false);
        this.a = rs5.q(list);
        this.b = mr4Var;
        lr4 a = mr4Var.a();
        sn2 sn2Var = mr4Var.L;
        if (sn2Var == null || !sn2Var.d()) {
            sn2Var = sn2.h;
        }
        a.K = sn2Var;
        new mr4(a);
        throw null;
    }

    @Override
    public final void i(long j) {
        this.c = j;
    }

    @Override
    public final void j() {
        km8 km8Var = this.f;
        if (km8Var.o >= -9223372036854775807L) {
            km8Var.e.j();
        }
    }

    @Override
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override
    public final void l() {
        int i = tta.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean m(long j, jr6 jr6Var) {
        long j2;
        long j3;
        int i;
        q4f.p(false);
        long j4 = j + this.c;
        km8 km8Var = this.f;
        lmc lmcVar = km8Var.i;
        if (lmcVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * lmcVar.c) + lmcVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = km8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                mr6 mr6Var = jr6Var.c;
                uq6 uq6Var = jr6Var.a;
                int i2 = jr6Var.b;
                Trace.beginSection("dropVideoBuffer");
                uq6Var.c(i2);
                Trace.endSection();
                mr6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = km8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean n(mr4 mr4Var) {
        boolean z;
        boolean z2;
        km8 km8Var = this.f;
        boolean z3 = true;
        if (km8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.p(z);
        sn2 sn2Var = mr4Var.L;
        if (sn2Var == null || !sn2Var.d()) {
            sn2Var = sn2.h;
        }
        int i = sn2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && zve.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        eob eobVar = km8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        km8Var.k = eobVar.a(myLooper, null);
                        km8Var.b.a();
                        throw null;
                    }
                }
            } catch (y15 e) {
                throw new wnc(e, mr4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !zve.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = zve.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            qnd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            sn2 sn2Var2 = sn2.h;
        } else if (i == 2 || i == 10) {
            sn2 sn2Var3 = sn2.h;
        }
        eob eobVar2 = km8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        km8Var.k = eobVar2.a(myLooper2, null);
        km8Var.b.a();
        throw null;
    }

    @Override
    public final void o(boolean z) {
        vq vqVar;
        km8 km8Var = this.f;
        pf3 pf3Var = km8Var.e;
        if (km8Var.n == 1) {
            km8Var.m++;
            pf3Var.o(z);
            while (true) {
                int s = km8Var.j.s();
                vqVar = km8Var.j;
                if (s <= 1) {
                    break;
                }
                vqVar.l();
            }
            if (vqVar.s() != 1) {
                km8Var.o = -9223372036854775807L;
                gob gobVar = km8Var.k;
                gobVar.getClass();
                gobVar.e(new vj8(km8Var, (byte) 5));
                return;
            }
            ((jm8) km8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void p(List list) {
        if (!this.a.equals(list)) {
            this.a = rs5.q(list);
            mr4 mr4Var = this.b;
            if (mr4Var == null) {
                return;
            }
            lr4 a = mr4Var.a();
            sn2 sn2Var = mr4Var.L;
            if (sn2Var == null || !sn2Var.d()) {
                sn2Var = sn2.h;
            }
            a.K = sn2Var;
            new mr4(a);
            throw null;
        }
    }

    @Override
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override
    public final void r(boolean z) {
        km8 km8Var = this.f;
        if (km8Var.d) {
            km8Var.e.r(z);
        }
    }

    @Override
    public final void release() {
        km8 km8Var = this.f;
        if (km8Var.n == 2) {
            return;
        }
        gob gobVar = km8Var.k;
        if (gobVar != null) {
            gobVar.f();
        }
        km8Var.l = null;
        km8Var.n = (byte) 2;
    }

    @Override
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void t(imc imcVar) {
        this.f.e.k = imcVar;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        km8 km8Var = this.f;
        if (km8Var.j.s() == 0) {
            km8Var.e.w();
            return;
        }
        vq vqVar = new vq();
        if (km8Var.j.s() <= 0) {
            km8Var.j = vqVar;
        } else {
            ((jm8) km8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void u() {
    }
}
