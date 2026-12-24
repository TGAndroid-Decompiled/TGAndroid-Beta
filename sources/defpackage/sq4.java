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
public final class sq4 implements t95, v95 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final tq2 g;
    public final a1d h;
    public final Executor i;
    public final d1d j;
    public final k7c l;
    public final s25 m;
    public final s25 n;
    public final ri o;
    public final boolean p;
    public int q;
    public int r;
    public qi3 s;
    public boolean t;
    public d6b v;
    public rq2 w;
    public boolean x;
    public boolean y;
    public f0c z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public r95 u = new wuf((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public sq4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, tq2 tq2Var, a1d a1dVar, Executor executor, d1d d1dVar, ri riVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = tq2Var;
        this.h = a1dVar;
        this.i = executor;
        this.j = d1dVar;
        this.o = riVar;
        this.p = z;
        this.l = new k7c(i, tq2.h(tq2Var));
        this.m = new s25(i);
        this.n = new s25(i);
    }

    @Override
    public final void a(long j) {
        this.h.f(new mj3(this, j, (byte) 2), true);
    }

    @Override
    public final void b() {
        this.h.h();
        if (this.k.isEmpty()) {
            rq2 rq2Var = this.w;
            rq2Var.getClass();
            rq2Var.z();
            this.t = false;
            return;
        }
        alf.q(!this.p);
        this.t = true;
    }

    @Override
    public final void c(n95 n95Var, u95 u95Var, final long j) {
        this.h.h();
        int i = (this.A > (-9223372036854775807L) ? 1 : (this.A == (-9223372036854775807L) ? 0 : -1));
        boolean z = false;
        Executor executor = this.i;
        if (i == 0) {
            executor.execute(new Runnable(this) {
                public final sq4 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    long j2 = j;
                    sq4 sq4Var = this.b;
                    switch (b) {
                        case 0:
                            sq4Var.j.i(j2, false);
                            return;
                        default:
                            sq4Var.j.i(j2, true);
                            return;
                    }
                }
            });
        }
        if (this.o == null) {
            if (this.p) {
                i(n95Var, u95Var, j, j * 1000);
            } else {
                rcc rccVar = new rcc(u95Var, j);
                ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
                concurrentLinkedQueue.add(rccVar);
                long j2 = this.A;
                if (j2 != -9223372036854775807L) {
                    if (j == j2) {
                        this.A = -9223372036854775807L;
                        executor.execute(new Runnable(this) {
                            public final sq4 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                long j22 = j;
                                sq4 sq4Var = this.b;
                                switch (b) {
                                    case 0:
                                        sq4Var.j.i(j22, false);
                                        return;
                                    default:
                                        sq4Var.j.i(j22, true);
                                        return;
                                }
                            }
                        });
                        i(n95Var, u95Var, j, System.nanoTime());
                        concurrentLinkedQueue.clear();
                    } else {
                        this.u.Z(u95Var);
                    }
                }
            }
            this.u.J();
            return;
        }
        if (this.l.d() > 0) {
            z = true;
        }
        alf.q(z);
        i(n95Var, u95Var, j, j * 1000);
    }

    @Override
    public final void d(u95 u95Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(Executor executor, sj3 sj3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(bb7 bb7Var) {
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
        qi3 qi3Var = this.s;
        if (qi3Var != null) {
            qi3Var.flush();
        }
        this.u.U0();
        ri riVar = this.o;
        if (riVar != null) {
            return;
        }
        while (true) {
            if (riVar == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                this.u.J();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void g(r95 r95Var) {
        int d;
        this.h.h();
        this.u = r95Var;
        int i = 0;
        while (true) {
            if (this.o == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                r95Var.J();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean h(n95 n95Var, int i, int i2) {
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
            d6b b = o3e.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new ln4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        f0c f0cVar = this.z;
        qi3 qi3Var = null;
        ri riVar = this.o;
        if (f0cVar == null) {
            if (riVar == null) {
                if (this.B != null) {
                    z4 = false;
                }
                alf.q(z4);
                qi3 qi3Var2 = this.s;
                if (qi3Var2 != null) {
                    qi3Var2.release();
                    this.s = null;
                }
                j3e.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            d6b d6bVar = this.v;
            i3 = d6bVar.a;
            i4 = d6bVar.b;
        } else {
            i3 = f0cVar.b;
            i4 = f0cVar.c;
        }
        tq2 tq2Var = this.g;
        if (f0cVar != null && this.B == null) {
            this.B = n95Var.s(this.d, f0cVar.a, tq2Var.c, f0cVar.e);
        }
        if (riVar != null) {
            this.l.c(n95Var, i3, i4);
        }
        qi3 qi3Var3 = this.s;
        if (qi3Var3 != null && (this.y || z || this.x)) {
            qi3Var3.release();
            this.s = null;
        } else {
            qi3Var = qi3Var3;
        }
        if (qi3Var == null) {
            f0c f0cVar2 = this.z;
            if (f0cVar2 == null) {
                i5 = 0;
            } else {
                i5 = f0cVar2.d;
            }
            ?? u06Var = new u06(4);
            u06Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                u06Var.c(new bca(f));
            }
            u06Var.c(k39.h(i3, i4));
            qi3 j = qi3.j(this.a, u06Var.g(), this.c, tq2Var, 0);
            d6b b2 = o3e.b(j.i, this.q, this.r);
            f0c f0cVar3 = this.z;
            if (f0cVar3 != null) {
                if (b2.a == f0cVar3.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                alf.q(z2);
                if (b2.b == f0cVar3.c) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                alf.q(z3);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(n95 n95Var, u95 u95Var, long j, long j2) {
        long j3;
        sq4 sq4Var;
        u95 u95Var2;
        boolean z;
        int i = (j2 > (-2L) ? 1 : (j2 == (-2L) ? 0 : -1));
        try {
        } catch (v0d e) {
            e = e;
        } catch (w95 e2) {
            e = e2;
        }
        if (i != 0) {
            try {
            } catch (v0d e3) {
                e = e3;
                sq4Var = this;
                this = u95Var;
                j3 = j;
                sq4Var.i.execute(new ij2(sq4Var, e, j3, (byte) 23));
                u95Var2 = this;
                sq4Var.u.Z(u95Var2);
                return;
            } catch (w95 e4) {
                e = e4;
                sq4Var = this;
                this = u95Var;
                j3 = j;
                sq4Var.i.execute(new ij2(sq4Var, e, j3, (byte) 23));
                u95Var2 = this;
                sq4Var.u.Z(u95Var2);
                return;
            }
            if (h(n95Var, u95Var.c, u95Var.d)) {
                long j4 = this.A;
                if (j4 != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || j == j4) {
                    if (this.z != null) {
                        sq4Var = this;
                        j3 = j;
                        try {
                            sq4Var.j(u95Var, j3, j2);
                            u95Var2 = u95Var;
                        } catch (v0d | w95 e5) {
                            e = e5;
                            this = u95Var;
                            sq4Var.i.execute(new ij2(sq4Var, e, j3, (byte) 23));
                            u95Var2 = this;
                            sq4Var.u.Z(u95Var2);
                            return;
                        }
                    } else {
                        sq4Var = this;
                        u95 u95Var3 = u95Var;
                        u95Var2 = u95Var3;
                        if (sq4Var.o != null) {
                            sq4Var.k(u95Var3, j);
                            u95Var2 = u95Var3;
                        }
                    }
                    sq4Var.u.Z(u95Var2);
                    return;
                }
            }
        }
        this.u.Z(u95Var);
        if (i == 0) {
            rq2 rq2Var = this.w;
            rq2Var.getClass();
            qs9 qs9Var = (qs9) rq2Var.e;
            if (qs9Var != null) {
                qs9Var.j(j);
            }
        }
    }

    public final void j(u95 u95Var, long j, long j2) {
        boolean z;
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        f0c f0cVar = this.z;
        f0cVar.getClass();
        qi3 qi3Var = this.s;
        qi3Var.getClass();
        int i = f0cVar.b;
        int i2 = f0cVar.c;
        EGLDisplay eGLDisplay = this.d;
        q2e.m(eGLDisplay, this.e, eGLSurface, i, i2);
        q2e.f();
        qi3Var.h(u95Var.a, j);
        if (j2 == -3) {
            if (j != -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        rq2 rq2Var = this.w;
        rq2Var.getClass();
        qs9 qs9Var = (qs9) rq2Var.e;
        if (qs9Var != null) {
            qs9Var.j(j);
        }
        re3.c();
    }

    public final void k(u95 u95Var, long j) {
        u95 f = this.l.f();
        this.m.b(j);
        q2e.n(f.b, f.c, f.d);
        q2e.f();
        qi3 qi3Var = this.s;
        qi3Var.getClass();
        qi3Var.h(u95Var.a, j);
        this.n.b(q2e.j());
        ri riVar = this.o;
        riVar.getClass();
        fx7 fx7Var = (fx7) riVar.c;
        int i = riVar.b;
        re3.c();
        rj3 rj3Var = fx7Var.o;
        rj3Var.getClass();
        tq2 tq2Var = fx7Var.b;
        synchronized (rj3Var) {
            alf.q(ayc.l(rj3Var.f, i));
            qj3 qj3Var = (qj3) rj3Var.f.get(i);
            alf.q(!qj3Var.b);
            alf.p("HDR input is not supported.", !tq2.h(tq2Var));
            tq2 tq2Var2 = rj3Var.l;
            if (tq2Var2 == null) {
                rj3Var.l = tq2Var;
                tq2Var2 = tq2Var;
            }
            alf.p("Mixing different ColorInfos is not supported.", tq2Var2.equals(tq2Var));
            rcc rccVar = new rcc(f, j);
            rj3Var.k.getClass();
            qj3Var.a.add(new pj3(this, rccVar, new cyf((byte) 29)));
            if (i == rj3Var.o) {
                rj3Var.d();
            } else {
                rj3Var.e(qj3Var);
            }
            rj3Var.e.f(new nj3(rj3Var, (byte) 1), true);
        }
    }

    @Override
    public final void release() {
        this.h.h();
        qi3 qi3Var = this.s;
        if (qi3Var != null) {
            qi3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                q2e.l(this.d, this.B);
                q2e.d();
            } catch (w95 e) {
                throw new v0d(e);
            }
        } finally {
            this.B = null;
        }
    }
}
