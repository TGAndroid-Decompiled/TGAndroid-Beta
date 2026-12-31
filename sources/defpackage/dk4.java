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
public final class dk4 implements s25, u25 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final jm2 g;
    public final pmf h;
    public final Executor i;
    public final smf j;
    public final aue l;
    public final xv4 m;
    public final xv4 n;
    public final qi o;
    public final boolean p;
    public int q;
    public int r;
    public wd3 s;
    public boolean t;
    public ypa v;
    public hm2 w;
    public boolean x;
    public boolean y;
    public xib z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public q25 u = new hsi((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public dk4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, jm2 jm2Var, pmf pmfVar, Executor executor, smf smfVar, qi qiVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = jm2Var;
        this.h = pmfVar;
        this.i = executor;
        this.j = smfVar;
        this.o = qiVar;
        this.p = z;
        this.l = new aue(i, jm2.h(jm2Var));
        this.m = new xv4(i);
        this.n = new xv4(i);
    }

    @Override
    public final void a(long j) {
        this.h.f(new se3(this, j, (byte) 2), true);
    }

    @Override
    public final void b() {
        this.h.h();
        if (this.k.isEmpty()) {
            hm2 hm2Var = this.w;
            hm2Var.getClass();
            hm2Var.D();
            this.t = false;
            return;
        }
        a7i.q(!this.p);
        this.t = true;
    }

    @Override
    public final void c(m25 m25Var, t25 t25Var, final long j) {
        this.h.h();
        int i = (this.A > (-9223372036854775807L) ? 1 : (this.A == (-9223372036854775807L) ? 0 : -1));
        boolean z = false;
        Executor executor = this.i;
        if (i == 0) {
            executor.execute(new Runnable(this) {
                public final dk4 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    long j2 = j;
                    dk4 dk4Var = this.b;
                    switch (b) {
                        case 0:
                            dk4Var.j.h(j2, false);
                            return;
                        default:
                            dk4Var.j.h(j2, true);
                            return;
                    }
                }
            });
        }
        if (this.o == null) {
            if (this.p) {
                i(m25Var, t25Var, j, j * 1000);
            } else {
                uye uyeVar = new uye(t25Var, j);
                ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
                concurrentLinkedQueue.add(uyeVar);
                long j2 = this.A;
                if (j2 != -9223372036854775807L) {
                    if (j == j2) {
                        this.A = -9223372036854775807L;
                        executor.execute(new Runnable(this) {
                            public final dk4 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                long j22 = j;
                                dk4 dk4Var = this.b;
                                switch (b) {
                                    case 0:
                                        dk4Var.j.h(j22, false);
                                        return;
                                    default:
                                        dk4Var.j.h(j22, true);
                                        return;
                                }
                            }
                        });
                        i(m25Var, t25Var, j, System.nanoTime());
                        concurrentLinkedQueue.clear();
                    } else {
                        this.u.E(t25Var);
                    }
                }
            }
            this.u.C();
            return;
        }
        if (this.l.d() > 0) {
            z = true;
        }
        a7i.q(z);
        i(m25Var, t25Var, j, j * 1000);
    }

    @Override
    public final void d(t25 t25Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(Executor executor, ye3 ye3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(f17 f17Var) {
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
        wd3 wd3Var = this.s;
        if (wd3Var != null) {
            wd3Var.flush();
        }
        this.u.t0();
        qi qiVar = this.o;
        if (qiVar != null) {
            return;
        }
        while (true) {
            if (qiVar == null) {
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
    public final void g(q25 q25Var) {
        int d;
        this.h.h();
        this.u = q25Var;
        int i = 0;
        while (true) {
            if (this.o == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                q25Var.C();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean h(m25 m25Var, int i, int i2) {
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
            ypa b = qog.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new hh4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        xib xibVar = this.z;
        wd3 wd3Var = null;
        qi qiVar = this.o;
        if (xibVar == null) {
            if (qiVar == null) {
                if (this.B != null) {
                    z4 = false;
                }
                a7i.q(z4);
                wd3 wd3Var2 = this.s;
                if (wd3Var2 != null) {
                    wd3Var2.release();
                    this.s = null;
                }
                log.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            ypa ypaVar = this.v;
            i3 = ypaVar.a;
            i4 = ypaVar.b;
        } else {
            i3 = xibVar.b;
            i4 = xibVar.c;
        }
        jm2 jm2Var = this.g;
        if (xibVar != null && this.B == null) {
            this.B = m25Var.q(this.d, xibVar.a, jm2Var.c, xibVar.e);
        }
        if (qiVar != null) {
            this.l.c(m25Var, i3, i4);
        }
        wd3 wd3Var3 = this.s;
        if (wd3Var3 != null && (this.y || z || this.x)) {
            wd3Var3.release();
            this.s = null;
        } else {
            wd3Var = wd3Var3;
        }
        if (wd3Var == null) {
            xib xibVar2 = this.z;
            if (xibVar2 == null) {
                i5 = 0;
            } else {
                i5 = xibVar2.d;
            }
            ?? pr5Var = new pr5(4);
            pr5Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                pr5Var.c(new ay9(f));
            }
            pr5Var.c(nr8.h(i3, i4));
            wd3 j = wd3.j(this.a, pr5Var.g(), this.c, jm2Var, 0);
            ypa b2 = qog.b(j.i, this.q, this.r);
            xib xibVar3 = this.z;
            if (xibVar3 != null) {
                if (b2.a == xibVar3.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a7i.q(z2);
                if (b2.b == xibVar3.c) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a7i.q(z3);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(m25 m25Var, t25 t25Var, long j, long j2) {
        long j3;
        dk4 dk4Var;
        t25 t25Var2;
        boolean z;
        int i = (j2 > (-2L) ? 1 : (j2 == (-2L) ? 0 : -1));
        try {
        } catch (kmf e) {
            e = e;
        } catch (v25 e2) {
            e = e2;
        }
        if (i != 0) {
            try {
            } catch (kmf e3) {
                e = e3;
                dk4Var = this;
                this = t25Var;
                j3 = j;
                dk4Var.i.execute(new bf2(dk4Var, e, j3, (byte) 23));
                t25Var2 = this;
                dk4Var.u.E(t25Var2);
                return;
            } catch (v25 e4) {
                e = e4;
                dk4Var = this;
                this = t25Var;
                j3 = j;
                dk4Var.i.execute(new bf2(dk4Var, e, j3, (byte) 23));
                t25Var2 = this;
                dk4Var.u.E(t25Var2);
                return;
            }
            if (h(m25Var, t25Var.c, t25Var.d)) {
                long j4 = this.A;
                if (j4 != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || j == j4) {
                    if (this.z != null) {
                        dk4Var = this;
                        j3 = j;
                        try {
                            dk4Var.j(t25Var, j3, j2);
                            t25Var2 = t25Var;
                        } catch (kmf | v25 e5) {
                            e = e5;
                            this = t25Var;
                            dk4Var.i.execute(new bf2(dk4Var, e, j3, (byte) 23));
                            t25Var2 = this;
                            dk4Var.u.E(t25Var2);
                            return;
                        }
                    } else {
                        dk4Var = this;
                        t25 t25Var3 = t25Var;
                        t25Var2 = t25Var3;
                        if (dk4Var.o != null) {
                            dk4Var.k(t25Var3, j);
                            t25Var2 = t25Var3;
                        }
                    }
                    dk4Var.u.E(t25Var2);
                    return;
                }
            }
        }
        this.u.E(t25Var);
        if (i == 0) {
            hm2 hm2Var = this.w;
            hm2Var.getClass();
            nf9 nf9Var = (nf9) hm2Var.e;
            if (nf9Var != null) {
                nf9Var.j(j);
            }
        }
    }

    public final void j(t25 t25Var, long j, long j2) {
        boolean z;
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        xib xibVar = this.z;
        xibVar.getClass();
        wd3 wd3Var = this.s;
        wd3Var.getClass();
        int i = xibVar.b;
        int i2 = xibVar.c;
        EGLDisplay eGLDisplay = this.d;
        wng.m(eGLDisplay, this.e, eGLSurface, i, i2);
        wng.f();
        wd3Var.h(t25Var.a, j);
        if (j2 == -3) {
            if (j != -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        hm2 hm2Var = this.w;
        hm2Var.getClass();
        nf9 nf9Var = (nf9) hm2Var.e;
        if (nf9Var != null) {
            nf9Var.j(j);
        }
        y93.c();
    }

    public final void k(t25 t25Var, long j) {
        t25 f = this.l.f();
        this.m.b(j);
        wng.n(f.b, f.c, f.d);
        wng.f();
        wd3 wd3Var = this.s;
        wd3Var.getClass();
        wd3Var.h(t25Var.a, j);
        this.n.b(wng.j());
        qi qiVar = this.o;
        qiVar.getClass();
        xm7 xm7Var = (xm7) qiVar.c;
        int i = qiVar.b;
        y93.c();
        xe3 xe3Var = xm7Var.o;
        xe3Var.getClass();
        jm2 jm2Var = xm7Var.b;
        synchronized (xe3Var) {
            a7i.q(pjf.l(xe3Var.f, i));
            we3 we3Var = (we3) xe3Var.f.get(i);
            a7i.q(!we3Var.b);
            a7i.p("HDR input is not supported.", !jm2.h(jm2Var));
            jm2 jm2Var2 = xe3Var.l;
            if (jm2Var2 == null) {
                xe3Var.l = jm2Var;
                jm2Var2 = jm2Var;
            }
            a7i.p("Mixing different ColorInfos is not supported.", jm2Var2.equals(jm2Var));
            uye uyeVar = new uye(f, j);
            xe3Var.k.getClass();
            we3Var.a.add(new ve3(this, uyeVar, new Object()));
            if (i == xe3Var.o) {
                xe3Var.d();
            } else {
                xe3Var.e(we3Var);
            }
            xe3Var.e.f(new te3(xe3Var, (byte) 1), true);
        }
    }

    @Override
    public final void release() {
        this.h.h();
        wd3 wd3Var = this.s;
        if (wd3Var != null) {
            wd3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                wng.l(this.d, this.B);
                wng.d();
            } catch (v25 e) {
                throw new kmf(e);
            }
        } finally {
            this.B = null;
        }
    }
}
