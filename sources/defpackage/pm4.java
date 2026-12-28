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
public final class pm4 implements l55, n55 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final wn2 g;
    public final qaf h;
    public final Executor i;
    public final taf j;
    public final aie l;
    public final my4 m;
    public final my4 n;
    public final oi o;
    public final boolean p;
    public int q;
    public int r;
    public mf3 s;
    public boolean t;
    public vua v;
    public un2 w;
    public boolean x;
    public boolean y;
    public aob z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public j55 u = new chi((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public pm4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, wn2 wn2Var, qaf qafVar, Executor executor, taf tafVar, oi oiVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = wn2Var;
        this.h = qafVar;
        this.i = executor;
        this.j = tafVar;
        this.o = oiVar;
        this.p = z;
        this.l = new aie(i, wn2.h(wn2Var));
        this.m = new my4(i);
        this.n = new my4(i);
    }

    @Override
    public final void a(long j) {
        this.h.f(new ig3(this, j, (byte) 2), true);
    }

    @Override
    public final void b() {
        this.h.h();
        if (this.k.isEmpty()) {
            un2 un2Var = this.w;
            un2Var.getClass();
            un2Var.B();
            this.t = false;
            return;
        }
        evh.q(!this.p);
        this.t = true;
    }

    @Override
    public final void c(f55 f55Var, m55 m55Var, final long j) {
        this.h.h();
        int i = (this.A > (-9223372036854775807L) ? 1 : (this.A == (-9223372036854775807L) ? 0 : -1));
        boolean z = false;
        Executor executor = this.i;
        if (i == 0) {
            executor.execute(new Runnable(this) {
                public final pm4 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    long j2 = j;
                    pm4 pm4Var = this.b;
                    switch (b) {
                        case 0:
                            pm4Var.j.h(j2, false);
                            return;
                        default:
                            pm4Var.j.h(j2, true);
                            return;
                    }
                }
            });
        }
        if (this.o == null) {
            if (this.p) {
                i(f55Var, m55Var, j, j * 1000);
            } else {
                xme xmeVar = new xme(m55Var, j);
                ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
                concurrentLinkedQueue.add(xmeVar);
                long j2 = this.A;
                if (j2 != -9223372036854775807L) {
                    if (j == j2) {
                        this.A = -9223372036854775807L;
                        executor.execute(new Runnable(this) {
                            public final pm4 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                long j22 = j;
                                pm4 pm4Var = this.b;
                                switch (b) {
                                    case 0:
                                        pm4Var.j.h(j22, false);
                                        return;
                                    default:
                                        pm4Var.j.h(j22, true);
                                        return;
                                }
                            }
                        });
                        i(f55Var, m55Var, j, System.nanoTime());
                        concurrentLinkedQueue.clear();
                    } else {
                        this.u.I(m55Var);
                    }
                }
            }
            this.u.C();
            return;
        }
        if (this.l.d() > 0) {
            z = true;
        }
        evh.q(z);
        i(f55Var, m55Var, j, j * 1000);
    }

    @Override
    public final void d(m55 m55Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(Executor executor, og3 og3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(w37 w37Var) {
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
        mf3 mf3Var = this.s;
        if (mf3Var != null) {
            mf3Var.flush();
        }
        this.u.E0();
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
    public final void g(j55 j55Var) {
        int d;
        this.h.h();
        this.u = j55Var;
        int i = 0;
        while (true) {
            if (this.o == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                j55Var.C();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean h(f55 f55Var, int i, int i2) {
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
            vua b = hdg.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new mj4(this, b, (byte) 12));
            }
        }
        this.v.getClass();
        aob aobVar = this.z;
        mf3 mf3Var = null;
        oi oiVar = this.o;
        if (aobVar == null) {
            if (oiVar == null) {
                if (this.B != null) {
                    z4 = false;
                }
                evh.q(z4);
                mf3 mf3Var2 = this.s;
                if (mf3Var2 != null) {
                    mf3Var2.release();
                    this.s = null;
                }
                cdg.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            vua vuaVar = this.v;
            i3 = vuaVar.a;
            i4 = vuaVar.b;
        } else {
            i3 = aobVar.b;
            i4 = aobVar.c;
        }
        wn2 wn2Var = this.g;
        if (aobVar != null && this.B == null) {
            this.B = f55Var.h(this.d, aobVar.a, wn2Var.c, aobVar.e);
        }
        if (oiVar != null) {
            this.l.c(f55Var, i3, i4);
        }
        mf3 mf3Var3 = this.s;
        if (mf3Var3 != null && (this.y || z || this.x)) {
            mf3Var3.release();
            this.s = null;
        } else {
            mf3Var = mf3Var3;
        }
        if (mf3Var == null) {
            aob aobVar2 = this.z;
            if (aobVar2 == null) {
                i5 = 0;
            } else {
                i5 = aobVar2.d;
            }
            ?? wu5Var = new wu5(4);
            wu5Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                wu5Var.c(new d2a(f));
            }
            wu5Var.c(tu8.h(i3, i4));
            mf3 j = mf3.j(this.a, wu5Var.g(), this.c, wn2Var, 0);
            vua b2 = hdg.b(j.i, this.q, this.r);
            aob aobVar3 = this.z;
            if (aobVar3 != null) {
                if (b2.a == aobVar3.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                evh.q(z2);
                if (b2.b == aobVar3.c) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                evh.q(z3);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(f55 f55Var, m55 m55Var, long j, long j2) {
        long j3;
        pm4 pm4Var;
        m55 m55Var2;
        boolean z;
        int i = (j2 > (-2L) ? 1 : (j2 == (-2L) ? 0 : -1));
        try {
        } catch (laf e) {
            e = e;
        } catch (o55 e2) {
            e = e2;
        }
        if (i != 0) {
            try {
            } catch (laf e3) {
                e = e3;
                pm4Var = this;
                this = m55Var;
                j3 = j;
                pm4Var.i.execute(new ng2(pm4Var, e, j3, (byte) 23));
                m55Var2 = this;
                pm4Var.u.I(m55Var2);
                return;
            } catch (o55 e4) {
                e = e4;
                pm4Var = this;
                this = m55Var;
                j3 = j;
                pm4Var.i.execute(new ng2(pm4Var, e, j3, (byte) 23));
                m55Var2 = this;
                pm4Var.u.I(m55Var2);
                return;
            }
            if (h(f55Var, m55Var.c, m55Var.d)) {
                long j4 = this.A;
                if (j4 != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || j == j4) {
                    if (this.z != null) {
                        pm4Var = this;
                        j3 = j;
                        try {
                            pm4Var.j(m55Var, j3, j2);
                            m55Var2 = m55Var;
                        } catch (laf | o55 e5) {
                            e = e5;
                            this = m55Var;
                            pm4Var.i.execute(new ng2(pm4Var, e, j3, (byte) 23));
                            m55Var2 = this;
                            pm4Var.u.I(m55Var2);
                            return;
                        }
                    } else {
                        pm4Var = this;
                        m55 m55Var3 = m55Var;
                        m55Var2 = m55Var3;
                        if (pm4Var.o != null) {
                            pm4Var.k(m55Var3, j);
                            m55Var2 = m55Var3;
                        }
                    }
                    pm4Var.u.I(m55Var2);
                    return;
                }
            }
        }
        this.u.I(m55Var);
        if (i == 0) {
            un2 un2Var = this.w;
            un2Var.getClass();
            gj9 gj9Var = (gj9) un2Var.e;
            if (gj9Var != null) {
                gj9Var.j(j);
            }
        }
    }

    public final void j(m55 m55Var, long j, long j2) {
        boolean z;
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        aob aobVar = this.z;
        aobVar.getClass();
        mf3 mf3Var = this.s;
        mf3Var.getClass();
        int i = aobVar.b;
        int i2 = aobVar.c;
        EGLDisplay eGLDisplay = this.d;
        ncg.m(eGLDisplay, this.e, eGLSurface, i, i2);
        ncg.f();
        mf3Var.h(m55Var.a, j);
        if (j2 == -3) {
            if (j != -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        un2 un2Var = this.w;
        un2Var.getClass();
        gj9 gj9Var = (gj9) un2Var.e;
        if (gj9Var != null) {
            gj9Var.j(j);
        }
        mb3.c();
    }

    public final void k(m55 m55Var, long j) {
        m55 f = this.l.f();
        this.m.b(j);
        ncg.n(f.b, f.c, f.d);
        ncg.f();
        mf3 mf3Var = this.s;
        mf3Var.getClass();
        mf3Var.h(m55Var.a, j);
        this.n.b(ncg.j());
        oi oiVar = this.o;
        oiVar.getClass();
        xp7 xp7Var = (xp7) oiVar.c;
        int i = oiVar.b;
        mb3.c();
        ng3 ng3Var = xp7Var.o;
        ng3Var.getClass();
        wn2 wn2Var = xp7Var.b;
        synchronized (ng3Var) {
            evh.q(t7f.l(ng3Var.f, i));
            mg3 mg3Var = (mg3) ng3Var.f.get(i);
            evh.q(!mg3Var.b);
            evh.p("HDR input is not supported.", !wn2.h(wn2Var));
            wn2 wn2Var2 = ng3Var.l;
            if (wn2Var2 == null) {
                ng3Var.l = wn2Var;
                wn2Var2 = wn2Var;
            }
            evh.p("Mixing different ColorInfos is not supported.", wn2Var2.equals(wn2Var));
            xme xmeVar = new xme(f, j);
            ng3Var.k.getClass();
            mg3Var.a.add(new lg3(this, xmeVar, new Object()));
            if (i == ng3Var.o) {
                ng3Var.d();
            } else {
                ng3Var.e(mg3Var);
            }
            ng3Var.e.f(new jg3(ng3Var, (byte) 1), true);
        }
    }

    @Override
    public final void release() {
        this.h.h();
        mf3 mf3Var = this.s;
        if (mf3Var != null) {
            mf3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                ncg.l(this.d, this.B);
                ncg.d();
            } catch (o55 e) {
                throw new laf(e);
            }
        } finally {
            this.B = null;
        }
    }
}
