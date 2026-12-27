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
public final class jq4 implements n95, p95 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final lq2 g;
    public final fke h;
    public final Executor i;
    public final ike j;
    public final oqd l;
    public final m25 m;
    public final m25 n;
    public final qi o;
    public final boolean p;
    public int q;
    public int r;
    public hi3 s;
    public boolean t;
    public w5b v;
    public jq2 w;
    public boolean x;
    public boolean y;
    public yzb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public l95 u = new ceh((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public jq4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, lq2 lq2Var, fke fkeVar, Executor executor, ike ikeVar, qi qiVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = lq2Var;
        this.h = fkeVar;
        this.i = executor;
        this.j = ikeVar;
        this.o = qiVar;
        this.p = z;
        this.l = new oqd(i, lq2.h(lq2Var));
        this.m = new m25(i);
        this.n = new m25(i);
    }

    @Override
    public final void a(long j) {
        this.h.f(new dj3(this, j, (byte) 2), true);
    }

    @Override
    public final void b() {
        this.h.h();
        if (this.k.isEmpty()) {
            jq2 jq2Var = this.w;
            jq2Var.getClass();
            jq2Var.w();
            this.t = false;
            return;
        }
        i4h.q(!this.p);
        this.t = true;
    }

    @Override
    public final void c(h95 h95Var, o95 o95Var, final long j) {
        this.h.h();
        int i = (this.A > (-9223372036854775807L) ? 1 : (this.A == (-9223372036854775807L) ? 0 : -1));
        boolean z = false;
        Executor executor = this.i;
        if (i == 0) {
            executor.execute(new Runnable(this) {
                public final jq4 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    long j2 = j;
                    jq4 jq4Var = this.b;
                    switch (b) {
                        case 0:
                            jq4Var.j.j(j2, false);
                            return;
                        default:
                            jq4Var.j.j(j2, true);
                            return;
                    }
                }
            });
        }
        if (this.o == null) {
            if (this.p) {
                i(h95Var, o95Var, j, j * 1000);
            } else {
                vvd vvdVar = new vvd(o95Var, j);
                ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
                concurrentLinkedQueue.add(vvdVar);
                long j2 = this.A;
                if (j2 != -9223372036854775807L) {
                    if (j == j2) {
                        this.A = -9223372036854775807L;
                        executor.execute(new Runnable(this) {
                            public final jq4 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                long j22 = j;
                                jq4 jq4Var = this.b;
                                switch (b) {
                                    case 0:
                                        jq4Var.j.j(j22, false);
                                        return;
                                    default:
                                        jq4Var.j.j(j22, true);
                                        return;
                                }
                            }
                        });
                        i(h95Var, o95Var, j, System.nanoTime());
                        concurrentLinkedQueue.clear();
                    } else {
                        this.u.M(o95Var);
                    }
                }
            }
            this.u.C();
            return;
        }
        if (this.l.d() > 0) {
            z = true;
        }
        i4h.q(z);
        i(h95Var, o95Var, j, j * 1000);
    }

    @Override
    public final void d(o95 o95Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(Executor executor, jj3 jj3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(ta7 ta7Var) {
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
        hi3 hi3Var = this.s;
        if (hi3Var != null) {
            hi3Var.flush();
        }
        this.u.N0();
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
    public final void g(l95 l95Var) {
        int d;
        this.h.h();
        this.u = l95Var;
        int i = 0;
        while (true) {
            if (this.o == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                l95Var.C();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean h(h95 h95Var, int i, int i2) {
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
            w5b b = xmf.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new en4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        yzb yzbVar = this.z;
        hi3 hi3Var = null;
        qi qiVar = this.o;
        if (yzbVar == null) {
            if (qiVar == null) {
                if (this.B != null) {
                    z4 = false;
                }
                i4h.q(z4);
                hi3 hi3Var2 = this.s;
                if (hi3Var2 != null) {
                    hi3Var2.release();
                    this.s = null;
                }
                rmf.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            w5b w5bVar = this.v;
            i3 = w5bVar.a;
            i4 = w5bVar.b;
        } else {
            i3 = yzbVar.b;
            i4 = yzbVar.c;
        }
        lq2 lq2Var = this.g;
        if (yzbVar != null && this.B == null) {
            this.B = h95Var.j(this.d, yzbVar.a, lq2Var.c, yzbVar.e);
        }
        if (qiVar != null) {
            this.l.c(h95Var, i3, i4);
        }
        hi3 hi3Var3 = this.s;
        if (hi3Var3 != null && (this.y || z || this.x)) {
            hi3Var3.release();
            this.s = null;
        } else {
            hi3Var = hi3Var3;
        }
        if (hi3Var == null) {
            yzb yzbVar2 = this.z;
            if (yzbVar2 == null) {
                i5 = 0;
            } else {
                i5 = yzbVar2.d;
            }
            ?? m06Var = new m06(4);
            m06Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                m06Var.c(new tba(f));
            }
            m06Var.c(g39.h(i3, i4));
            hi3 j = hi3.j(this.a, m06Var.g(), this.c, lq2Var, 0);
            w5b b2 = xmf.b(j.i, this.q, this.r);
            yzb yzbVar3 = this.z;
            if (yzbVar3 != null) {
                if (b2.a == yzbVar3.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i4h.q(z2);
                if (b2.b == yzbVar3.c) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i4h.q(z3);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(h95 h95Var, o95 o95Var, long j, long j2) {
        long j3;
        jq4 jq4Var;
        o95 o95Var2;
        boolean z;
        int i = (j2 > (-2L) ? 1 : (j2 == (-2L) ? 0 : -1));
        try {
        } catch (ake e) {
            e = e;
        } catch (q95 e2) {
            e = e2;
        }
        if (i != 0) {
            try {
            } catch (ake e3) {
                e = e3;
                jq4Var = this;
                this = o95Var;
                j3 = j;
                jq4Var.i.execute(new zi2(jq4Var, e, j3, (byte) 23));
                o95Var2 = this;
                jq4Var.u.M(o95Var2);
                return;
            } catch (q95 e4) {
                e = e4;
                jq4Var = this;
                this = o95Var;
                j3 = j;
                jq4Var.i.execute(new zi2(jq4Var, e, j3, (byte) 23));
                o95Var2 = this;
                jq4Var.u.M(o95Var2);
                return;
            }
            if (h(h95Var, o95Var.c, o95Var.d)) {
                long j4 = this.A;
                if (j4 != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || j == j4) {
                    if (this.z != null) {
                        jq4Var = this;
                        j3 = j;
                        try {
                            jq4Var.j(o95Var, j3, j2);
                            o95Var2 = o95Var;
                        } catch (ake | q95 e5) {
                            e = e5;
                            this = o95Var;
                            jq4Var.i.execute(new zi2(jq4Var, e, j3, (byte) 23));
                            o95Var2 = this;
                            jq4Var.u.M(o95Var2);
                            return;
                        }
                    } else {
                        jq4Var = this;
                        o95 o95Var3 = o95Var;
                        o95Var2 = o95Var3;
                        if (jq4Var.o != null) {
                            jq4Var.k(o95Var3, j);
                            o95Var2 = o95Var3;
                        }
                    }
                    jq4Var.u.M(o95Var2);
                    return;
                }
            }
        }
        this.u.M(o95Var);
        if (i == 0) {
            jq2 jq2Var = this.w;
            jq2Var.getClass();
            ks9 ks9Var = (ks9) jq2Var.e;
            if (ks9Var != null) {
                ks9Var.j(j);
            }
        }
    }

    public final void j(o95 o95Var, long j, long j2) {
        boolean z;
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        yzb yzbVar = this.z;
        yzbVar.getClass();
        hi3 hi3Var = this.s;
        hi3Var.getClass();
        int i = yzbVar.b;
        int i2 = yzbVar.c;
        EGLDisplay eGLDisplay = this.d;
        ylf.m(eGLDisplay, this.e, eGLSurface, i, i2);
        ylf.f();
        hi3Var.h(o95Var.a, j);
        if (j2 == -3) {
            if (j != -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        jq2 jq2Var = this.w;
        jq2Var.getClass();
        ks9 ks9Var = (ks9) jq2Var.e;
        if (ks9Var != null) {
            ks9Var.j(j);
        }
        je3.c();
    }

    public final void k(o95 o95Var, long j) {
        o95 f = this.l.f();
        this.m.b(j);
        ylf.n(f.b, f.c, f.d);
        ylf.f();
        hi3 hi3Var = this.s;
        hi3Var.getClass();
        hi3Var.h(o95Var.a, j);
        this.n.b(ylf.j());
        qi qiVar = this.o;
        qiVar.getClass();
        bx7 bx7Var = (bx7) qiVar.c;
        int i = qiVar.b;
        je3.c();
        ij3 ij3Var = bx7Var.o;
        ij3Var.getClass();
        lq2 lq2Var = bx7Var.b;
        synchronized (ij3Var) {
            i4h.q(ghe.l(ij3Var.f, i));
            hj3 hj3Var = (hj3) ij3Var.f.get(i);
            i4h.q(!hj3Var.b);
            i4h.p("HDR input is not supported.", !lq2.h(lq2Var));
            lq2 lq2Var2 = ij3Var.l;
            if (lq2Var2 == null) {
                ij3Var.l = lq2Var;
                lq2Var2 = lq2Var;
            }
            i4h.p("Mixing different ColorInfos is not supported.", lq2Var2.equals(lq2Var));
            vvd vvdVar = new vvd(f, j);
            ij3Var.k.getClass();
            hj3Var.a.add(new gj3(this, vvdVar, new ihh((byte) 29)));
            if (i == ij3Var.o) {
                ij3Var.d();
            } else {
                ij3Var.e(hj3Var);
            }
            ij3Var.e.f(new ej3(ij3Var, (byte) 1), true);
        }
    }

    @Override
    public final void release() {
        this.h.h();
        hi3 hi3Var = this.s;
        if (hi3Var != null) {
            hi3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                ylf.l(this.d, this.B);
                ylf.d();
            } catch (q95 e) {
                throw new ake(e);
            }
        } finally {
            this.B = null;
        }
    }
}
