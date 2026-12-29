package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
public final class qm4 implements m55, o55 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final xn2 g;
    public final mef h;
    public final Executor i;
    public final pef j;
    public final yke l;
    public final ny4 m;
    public final ny4 n;
    public final oi o;
    public final boolean p;
    public int q;
    public int r;
    public nf3 s;
    public boolean t;
    public pwa v;
    public vn2 w;
    public boolean x;
    public boolean y;
    public iqb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public k55 u = new wki((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public qm4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, xn2 xn2Var, mef mefVar, Executor executor, pef pefVar, oi oiVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = xn2Var;
        this.h = mefVar;
        this.i = executor;
        this.j = pefVar;
        this.o = oiVar;
        this.p = z;
        this.l = new yke(i, xn2.h(xn2Var));
        this.m = new ny4(i);
        this.n = new ny4(i);
    }

    @Override
    public final void a(long j) {
        this.h.f(new jg3(this, j, (byte) 2), true);
    }

    @Override
    public final void b() {
        this.h.h();
        if (this.k.isEmpty()) {
            vn2 vn2Var = this.w;
            vn2Var.getClass();
            vn2Var.B();
            this.t = false;
            return;
        }
        wyh.q(!this.p);
        this.t = true;
    }

    @Override
    public final void c(g55 g55Var, n55 n55Var, final long j) {
        this.h.h();
        int i = (this.A > (-9223372036854775807L) ? 1 : (this.A == (-9223372036854775807L) ? 0 : -1));
        boolean z = false;
        Executor executor = this.i;
        if (i == 0) {
            executor.execute(new Runnable(this) {
                public final qm4 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    long j2 = j;
                    qm4 qm4Var = this.b;
                    switch (b) {
                        case 0:
                            qm4Var.j.h(j2, false);
                            return;
                        default:
                            qm4Var.j.h(j2, true);
                            return;
                    }
                }
            });
        }
        if (this.o == null) {
            if (this.p) {
                i(g55Var, n55Var, j, j * 1000);
            } else {
                ype ypeVar = new ype(n55Var, j);
                ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
                concurrentLinkedQueue.add(ypeVar);
                long j2 = this.A;
                if (j2 != -9223372036854775807L) {
                    if (j == j2) {
                        this.A = -9223372036854775807L;
                        executor.execute(new Runnable(this) {
                            public final qm4 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                long j22 = j;
                                qm4 qm4Var = this.b;
                                switch (b) {
                                    case 0:
                                        qm4Var.j.h(j22, false);
                                        return;
                                    default:
                                        qm4Var.j.h(j22, true);
                                        return;
                                }
                            }
                        });
                        i(g55Var, n55Var, j, System.nanoTime());
                        concurrentLinkedQueue.clear();
                    } else {
                        this.u.I(n55Var);
                    }
                }
            }
            this.u.C();
            return;
        }
        if (this.l.d() > 0) {
            z = true;
        }
        wyh.q(z);
        i(g55Var, n55Var, j, j * 1000);
    }

    @Override
    public final void d(n55 n55Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(Executor executor, pg3 pg3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(d57 d57Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void flush() {
        int d;
        this.h.h();
        this.k.clear();
        int i = 0;
        this.t = false;
        this.A = -9223372036854775807L;
        nf3 nf3Var = this.s;
        if (nf3Var != null) {
            nf3Var.flush();
        }
        this.u.F0();
        oi oiVar = this.o;
        if (oiVar != null) {
            return;
        }
        while (true) {
            if (oiVar == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                this.u.C();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void g(k55 k55Var) {
        int d;
        this.h.h();
        this.u = k55Var;
        int i = 0;
        while (true) {
            if (this.o == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                k55Var.C();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean h(g55 g55Var, int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if (this.q == i && this.r == i2 && this.v != null) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = this.b;
        if (z) {
            this.q = i;
            this.r = i2;
            pwa b = zgg.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new nj4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        iqb iqbVar = this.z;
        nf3 nf3Var = null;
        oi oiVar = this.o;
        if (iqbVar == null) {
            if (oiVar == null) {
                if (this.B != null) {
                    z4 = false;
                }
                wyh.q(z4);
                nf3 nf3Var2 = this.s;
                if (nf3Var2 != null) {
                    nf3Var2.release();
                    this.s = null;
                }
                tgg.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            pwa pwaVar = this.v;
            i3 = pwaVar.a;
            i4 = pwaVar.b;
        } else {
            i3 = iqbVar.b;
            i4 = iqbVar.c;
        }
        xn2 xn2Var = this.g;
        if (iqbVar != null && this.B == null) {
            this.B = g55Var.h(this.d, iqbVar.a, xn2Var.c, iqbVar.e);
        }
        if (oiVar != null) {
            this.l.c(g55Var, i3, i4);
        }
        nf3 nf3Var3 = this.s;
        if (nf3Var3 != null && (this.y || z || this.x)) {
            nf3Var3.release();
            this.s = null;
        } else {
            nf3Var = nf3Var3;
        }
        if (nf3Var == null) {
            iqb iqbVar2 = this.z;
            if (iqbVar2 == null) {
                i5 = 0;
            } else {
                i5 = iqbVar2.d;
            }
            ?? yu5Var = new yu5(4);
            yu5Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                yu5Var.c(new y3a(f));
            }
            yu5Var.c(mw8.h(i3, i4));
            nf3 j = nf3.j(this.a, yu5Var.g(), this.c, xn2Var, 0);
            pwa b2 = zgg.b(j.i, this.q, this.r);
            iqb iqbVar3 = this.z;
            if (iqbVar3 != null) {
                if (b2.a == iqbVar3.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wyh.q(z2);
                if (b2.b == iqbVar3.c) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                wyh.q(z3);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(g55 g55Var, n55 n55Var, long j, long j2) {
        long j3;
        qm4 qm4Var;
        n55 n55Var2;
        boolean z;
        int i = (j2 > (-2L) ? 1 : (j2 == (-2L) ? 0 : -1));
        try {
        } catch (hef e) {
            e = e;
        } catch (p55 e2) {
            e = e2;
        }
        if (i != 0) {
            try {
            } catch (hef e3) {
                e = e3;
                qm4Var = this;
                this = n55Var;
                j3 = j;
                qm4Var.i.execute(new og2(qm4Var, e, j3, (byte) 23));
                n55Var2 = this;
                qm4Var.u.I(n55Var2);
                return;
            } catch (p55 e4) {
                e = e4;
                qm4Var = this;
                this = n55Var;
                j3 = j;
                qm4Var.i.execute(new og2(qm4Var, e, j3, (byte) 23));
                n55Var2 = this;
                qm4Var.u.I(n55Var2);
                return;
            }
            if (h(g55Var, n55Var.c, n55Var.d)) {
                long j4 = this.A;
                if (j4 != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || j == j4) {
                    if (this.z != null) {
                        qm4Var = this;
                        j3 = j;
                        try {
                            qm4Var.j(n55Var, j3, j2);
                            n55Var2 = n55Var;
                        } catch (hef | p55 e5) {
                            e = e5;
                            this = n55Var;
                            qm4Var.i.execute(new og2(qm4Var, e, j3, (byte) 23));
                            n55Var2 = this;
                            qm4Var.u.I(n55Var2);
                            return;
                        }
                    } else {
                        qm4Var = this;
                        n55 n55Var3 = n55Var;
                        n55Var2 = n55Var3;
                        if (qm4Var.o != null) {
                            qm4Var.k(n55Var3, j);
                            n55Var2 = n55Var3;
                        }
                    }
                    qm4Var.u.I(n55Var2);
                    return;
                }
            }
        }
        this.u.I(n55Var);
        if (i == 0) {
            vn2 vn2Var = this.w;
            vn2Var.getClass();
            yk9 yk9Var = (yk9) vn2Var.e;
            if (yk9Var != null) {
                yk9Var.j(j);
            }
        }
    }

    public final void j(n55 n55Var, long j, long j2) {
        boolean z;
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        iqb iqbVar = this.z;
        iqbVar.getClass();
        nf3 nf3Var = this.s;
        nf3Var.getClass();
        int i = iqbVar.b;
        int i2 = iqbVar.c;
        EGLDisplay eGLDisplay = this.d;
        agg.m(eGLDisplay, this.e, eGLSurface, i, i2);
        agg.f();
        nf3Var.h(n55Var.a, j);
        if (j2 == -3) {
            if (j != -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        vn2 vn2Var = this.w;
        vn2Var.getClass();
        yk9 yk9Var = (yk9) vn2Var.e;
        if (yk9Var != null) {
            yk9Var.j(j);
        }
        nb3.c();
    }

    public final void k(n55 n55Var, long j) {
        n55 f = this.l.f();
        this.m.b(j);
        agg.n(f.b, f.c, f.d);
        agg.f();
        nf3 nf3Var = this.s;
        nf3Var.getClass();
        nf3Var.h(n55Var.a, j);
        this.n.b(agg.j());
        oi oiVar = this.o;
        oiVar.getClass();
        cr7 cr7Var = (cr7) oiVar.c;
        int i = oiVar.b;
        nb3.c();
        og3 og3Var = cr7Var.o;
        og3Var.getClass();
        xn2 xn2Var = cr7Var.b;
        synchronized (og3Var) {
            wyh.q(lbf.l(og3Var.f, i));
            ng3 ng3Var = (ng3) og3Var.f.get(i);
            wyh.q(!ng3Var.b);
            wyh.p("HDR input is not supported.", !xn2.h(xn2Var));
            xn2 xn2Var2 = og3Var.l;
            if (xn2Var2 == null) {
                og3Var.l = xn2Var;
                xn2Var2 = xn2Var;
            }
            wyh.p("Mixing different ColorInfos is not supported.", xn2Var2.equals(xn2Var));
            ype ypeVar = new ype(f, j);
            og3Var.k.getClass();
            ng3Var.a.add(new mg3(this, ypeVar, new Object()));
            if (i == og3Var.o) {
                og3Var.d();
            } else {
                og3Var.e(ng3Var);
            }
            og3Var.e.f(new kg3(og3Var, (byte) 1), true);
        }
    }

    @Override
    public final void release() {
        this.h.h();
        nf3 nf3Var = this.s;
        if (nf3Var != null) {
            nf3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                agg.l(this.d, this.B);
                agg.d();
            } catch (p55 e) {
                throw new hef(e);
            }
        } finally {
            this.B = null;
        }
    }
}
