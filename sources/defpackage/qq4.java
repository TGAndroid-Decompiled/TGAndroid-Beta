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
public final class qq4 implements r95, t95 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final rq2 g;
    public final ozc h;
    public final Executor i;
    public final rzc j;
    public final d6c l;
    public final q25 m;
    public final q25 n;
    public final ri o;
    public final boolean p;
    public int q;
    public int r;
    public oi3 s;
    public boolean t;
    public e5b v;
    public pq2 w;
    public boolean x;
    public boolean y;
    public yyb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public p95 u = new ntf((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public qq4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, rq2 rq2Var, ozc ozcVar, Executor executor, rzc rzcVar, ri riVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = rq2Var;
        this.h = ozcVar;
        this.i = executor;
        this.j = rzcVar;
        this.o = riVar;
        this.p = z;
        this.l = new d6c(i, rq2.h(rq2Var));
        this.m = new q25(i);
        this.n = new q25(i);
    }

    @Override
    public final void a(long j) {
        this.h.f(new kj3(this, j, (byte) 2), true);
    }

    @Override
    public final void b() {
        this.h.h();
        if (this.k.isEmpty()) {
            pq2 pq2Var = this.w;
            pq2Var.getClass();
            pq2Var.z();
            this.t = false;
            return;
        }
        tjf.q(!this.p);
        this.t = true;
    }

    @Override
    public final void c(l95 l95Var, s95 s95Var, final long j) {
        this.h.h();
        int i = (this.A > (-9223372036854775807L) ? 1 : (this.A == (-9223372036854775807L) ? 0 : -1));
        boolean z = false;
        Executor executor = this.i;
        if (i == 0) {
            executor.execute(new Runnable(this) {
                public final qq4 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    long j2 = j;
                    qq4 qq4Var = this.b;
                    switch (b) {
                        case 0:
                            qq4Var.j.i(j2, false);
                            return;
                        default:
                            qq4Var.j.i(j2, true);
                            return;
                    }
                }
            });
        }
        if (this.o == null) {
            if (this.p) {
                i(l95Var, s95Var, j, j * 1000);
            } else {
                gbc gbcVar = new gbc(s95Var, j);
                ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
                concurrentLinkedQueue.add(gbcVar);
                long j2 = this.A;
                if (j2 != -9223372036854775807L) {
                    if (j == j2) {
                        this.A = -9223372036854775807L;
                        executor.execute(new Runnable(this) {
                            public final qq4 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                long j22 = j;
                                qq4 qq4Var = this.b;
                                switch (b) {
                                    case 0:
                                        qq4Var.j.i(j22, false);
                                        return;
                                    default:
                                        qq4Var.j.i(j22, true);
                                        return;
                                }
                            }
                        });
                        i(l95Var, s95Var, j, System.nanoTime());
                        concurrentLinkedQueue.clear();
                    } else {
                        this.u.Y(s95Var);
                    }
                }
            }
            this.u.J();
            return;
        }
        if (this.l.d() > 0) {
            z = true;
        }
        tjf.q(z);
        i(l95Var, s95Var, j, j * 1000);
    }

    @Override
    public final void d(s95 s95Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(Executor executor, qj3 qj3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(ma7 ma7Var) {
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
        oi3 oi3Var = this.s;
        if (oi3Var != null) {
            oi3Var.flush();
        }
        this.u.T0();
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
    public final void g(p95 p95Var) {
        int d;
        this.h.h();
        this.u = p95Var;
        int i = 0;
        while (true) {
            if (this.o == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                p95Var.J();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean h(l95 l95Var, int i, int i2) {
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
            e5b b = h2e.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new jn4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        yyb yybVar = this.z;
        oi3 oi3Var = null;
        ri riVar = this.o;
        if (yybVar == null) {
            if (riVar == null) {
                if (this.B != null) {
                    z4 = false;
                }
                tjf.q(z4);
                oi3 oi3Var2 = this.s;
                if (oi3Var2 != null) {
                    oi3Var2.release();
                    this.s = null;
                }
                b2e.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            e5b e5bVar = this.v;
            i3 = e5bVar.a;
            i4 = e5bVar.b;
        } else {
            i3 = yybVar.b;
            i4 = yybVar.c;
        }
        rq2 rq2Var = this.g;
        if (yybVar != null && this.B == null) {
            this.B = l95Var.s(this.d, yybVar.a, rq2Var.c, yybVar.e);
        }
        if (riVar != null) {
            this.l.c(l95Var, i3, i4);
        }
        oi3 oi3Var3 = this.s;
        if (oi3Var3 != null && (this.y || z || this.x)) {
            oi3Var3.release();
            this.s = null;
        } else {
            oi3Var = oi3Var3;
        }
        if (oi3Var == null) {
            yyb yybVar2 = this.z;
            if (yybVar2 == null) {
                i5 = 0;
            } else {
                i5 = yybVar2.d;
            }
            ?? q06Var = new q06(4);
            q06Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                q06Var.c(new bba(f));
            }
            q06Var.c(k29.h(i3, i4));
            oi3 j = oi3.j(this.a, q06Var.g(), this.c, rq2Var, 0);
            e5b b2 = h2e.b(j.i, this.q, this.r);
            yyb yybVar3 = this.z;
            if (yybVar3 != null) {
                if (b2.a == yybVar3.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tjf.q(z2);
                if (b2.b == yybVar3.c) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tjf.q(z3);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(l95 l95Var, s95 s95Var, long j, long j2) {
        long j3;
        qq4 qq4Var;
        s95 s95Var2;
        boolean z;
        int i = (j2 > (-2L) ? 1 : (j2 == (-2L) ? 0 : -1));
        try {
        } catch (jzc e) {
            e = e;
        } catch (u95 e2) {
            e = e2;
        }
        if (i != 0) {
            try {
            } catch (jzc e3) {
                e = e3;
                qq4Var = this;
                this = s95Var;
                j3 = j;
                qq4Var.i.execute(new gj2(qq4Var, e, j3, (byte) 23));
                s95Var2 = this;
                qq4Var.u.Y(s95Var2);
                return;
            } catch (u95 e4) {
                e = e4;
                qq4Var = this;
                this = s95Var;
                j3 = j;
                qq4Var.i.execute(new gj2(qq4Var, e, j3, (byte) 23));
                s95Var2 = this;
                qq4Var.u.Y(s95Var2);
                return;
            }
            if (h(l95Var, s95Var.c, s95Var.d)) {
                long j4 = this.A;
                if (j4 != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || j == j4) {
                    if (this.z != null) {
                        qq4Var = this;
                        j3 = j;
                        try {
                            qq4Var.j(s95Var, j3, j2);
                            s95Var2 = s95Var;
                        } catch (jzc | u95 e5) {
                            e = e5;
                            this = s95Var;
                            qq4Var.i.execute(new gj2(qq4Var, e, j3, (byte) 23));
                            s95Var2 = this;
                            qq4Var.u.Y(s95Var2);
                            return;
                        }
                    } else {
                        qq4Var = this;
                        s95 s95Var3 = s95Var;
                        s95Var2 = s95Var3;
                        if (qq4Var.o != null) {
                            qq4Var.k(s95Var3, j);
                            s95Var2 = s95Var3;
                        }
                    }
                    qq4Var.u.Y(s95Var2);
                    return;
                }
            }
        }
        this.u.Y(s95Var);
        if (i == 0) {
            pq2 pq2Var = this.w;
            pq2Var.getClass();
            qr9 qr9Var = (qr9) pq2Var.e;
            if (qr9Var != null) {
                qr9Var.j(j);
            }
        }
    }

    public final void j(s95 s95Var, long j, long j2) {
        boolean z;
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        yyb yybVar = this.z;
        yybVar.getClass();
        oi3 oi3Var = this.s;
        oi3Var.getClass();
        int i = yybVar.b;
        int i2 = yybVar.c;
        EGLDisplay eGLDisplay = this.d;
        i1e.m(eGLDisplay, this.e, eGLSurface, i, i2);
        i1e.f();
        oi3Var.h(s95Var.a, j);
        if (j2 == -3) {
            if (j != -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        pq2 pq2Var = this.w;
        pq2Var.getClass();
        qr9 qr9Var = (qr9) pq2Var.e;
        if (qr9Var != null) {
            qr9Var.j(j);
        }
        pe3.c();
    }

    public final void k(s95 s95Var, long j) {
        s95 f = this.l.f();
        this.m.b(j);
        i1e.n(f.b, f.c, f.d);
        i1e.f();
        oi3 oi3Var = this.s;
        oi3Var.getClass();
        oi3Var.h(s95Var.a, j);
        this.n.b(i1e.j());
        ri riVar = this.o;
        riVar.getClass();
        rw7 rw7Var = (rw7) riVar.c;
        int i = riVar.b;
        pe3.c();
        pj3 pj3Var = rw7Var.o;
        pj3Var.getClass();
        rq2 rq2Var = rw7Var.b;
        synchronized (pj3Var) {
            tjf.q(swc.l(pj3Var.f, i));
            oj3 oj3Var = (oj3) pj3Var.f.get(i);
            tjf.q(!oj3Var.b);
            tjf.p("HDR input is not supported.", !rq2.h(rq2Var));
            rq2 rq2Var2 = pj3Var.l;
            if (rq2Var2 == null) {
                pj3Var.l = rq2Var;
                rq2Var2 = rq2Var;
            }
            tjf.p("Mixing different ColorInfos is not supported.", rq2Var2.equals(rq2Var));
            gbc gbcVar = new gbc(f, j);
            pj3Var.k.getClass();
            oj3Var.a.add(new nj3(this, gbcVar, new twf((byte) 29)));
            if (i == pj3Var.o) {
                pj3Var.d();
            } else {
                pj3Var.e(oj3Var);
            }
            pj3Var.e.f(new lj3(pj3Var, (byte) 1), true);
        }
    }

    @Override
    public final void release() {
        this.h.h();
        oi3 oi3Var = this.s;
        if (oi3Var != null) {
            oi3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                i1e.l(this.d, this.B);
                i1e.d();
            } catch (u95 e) {
                throw new jzc(e);
            }
        } finally {
            this.B = null;
        }
    }
}
