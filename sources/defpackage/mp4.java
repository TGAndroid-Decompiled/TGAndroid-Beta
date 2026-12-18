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
public final class mp4 implements k85, m85 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final rp2 g;
    public final pyc h;
    public final Executor i;
    public final syc j;
    public final i5c l;
    public final o15 m;
    public final o15 n;
    public final rh o;
    public final boolean p;
    public int q;
    public int r;
    public lh3 s;
    public boolean t;
    public h4b v;
    public pp2 w;
    public boolean x;
    public boolean y;
    public dyb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public i85 u = new jsf((byte) 20);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public mp4(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, rp2 rp2Var, pyc pycVar, Executor executor, syc sycVar, rh rhVar, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = rp2Var;
        this.h = pycVar;
        this.i = executor;
        this.j = sycVar;
        this.o = rhVar;
        this.p = z;
        this.l = new i5c(i, rp2.h(rp2Var));
        this.m = new o15(i);
        this.n = new o15(i);
    }

    @Override
    public final void a(long j) {
        this.h.f(new hi3(this, j, (byte) 2), true);
    }

    @Override
    public final void b() {
        this.h.h();
        if (this.k.isEmpty()) {
            pp2 pp2Var = this.w;
            pp2Var.getClass();
            pp2Var.z();
            this.t = false;
            return;
        }
        nif.q(!this.p);
        this.t = true;
    }

    @Override
    public final void c(e85 e85Var, l85 l85Var, final long j) {
        this.h.h();
        int i = (this.A > (-9223372036854775807L) ? 1 : (this.A == (-9223372036854775807L) ? 0 : -1));
        boolean z = false;
        Executor executor = this.i;
        if (i == 0) {
            executor.execute(new Runnable(this) {
                public final mp4 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    long j2 = j;
                    mp4 mp4Var = this.b;
                    switch (b) {
                        case 0:
                            mp4Var.j.i(j2, false);
                            return;
                        default:
                            mp4Var.j.i(j2, true);
                            return;
                    }
                }
            });
        }
        if (this.o == null) {
            if (this.p) {
                i(e85Var, l85Var, j, j * 1000);
            } else {
                pac pacVar = new pac(l85Var, j);
                ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
                concurrentLinkedQueue.add(pacVar);
                long j2 = this.A;
                if (j2 != -9223372036854775807L) {
                    if (j == j2) {
                        this.A = -9223372036854775807L;
                        executor.execute(new Runnable(this) {
                            public final mp4 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                long j22 = j;
                                mp4 mp4Var = this.b;
                                switch (b) {
                                    case 0:
                                        mp4Var.j.i(j22, false);
                                        return;
                                    default:
                                        mp4Var.j.i(j22, true);
                                        return;
                                }
                            }
                        });
                        i(e85Var, l85Var, j, System.nanoTime());
                        concurrentLinkedQueue.clear();
                    } else {
                        this.u.g0(l85Var);
                    }
                }
            }
            this.u.G();
            return;
        }
        if (this.l.d() > 0) {
            z = true;
        }
        nif.q(z);
        i(e85Var, l85Var, j, j * 1000);
    }

    @Override
    public final void d(l85 l85Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(Executor executor, ni3 ni3Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(p97 p97Var) {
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
        lh3 lh3Var = this.s;
        if (lh3Var != null) {
            lh3Var.flush();
        }
        this.u.O0();
        rh rhVar = this.o;
        if (rhVar != null) {
            return;
        }
        while (true) {
            if (rhVar == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                this.u.G();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void g(i85 i85Var) {
        int d;
        this.h.h();
        this.u = i85Var;
        int i = 0;
        while (true) {
            if (this.o == null) {
                d = 1;
            } else {
                d = this.l.d();
            }
            if (i < d) {
                i85Var.G();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean h(e85 e85Var, int i, int i2) {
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
            h4b b = a1e.b(arrayList, i, i2);
            if (!Objects.equals(this.v, b)) {
                this.v = b;
                this.i.execute(new hm4(this, b, (byte) 11));
            }
        }
        this.v.getClass();
        dyb dybVar = this.z;
        lh3 lh3Var = null;
        rh rhVar = this.o;
        if (dybVar == null) {
            if (rhVar == null) {
                if (this.B != null) {
                    z4 = false;
                }
                nif.q(z4);
                lh3 lh3Var2 = this.s;
                if (lh3Var2 != null) {
                    lh3Var2.release();
                    this.s = null;
                }
                v0e.g("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
                return false;
            }
            h4b h4bVar = this.v;
            i3 = h4bVar.a;
            i4 = h4bVar.b;
        } else {
            i3 = dybVar.b;
            i4 = dybVar.c;
        }
        rp2 rp2Var = this.g;
        if (dybVar != null && this.B == null) {
            this.B = e85Var.h(this.d, dybVar.a, rp2Var.c, dybVar.e);
        }
        if (rhVar != null) {
            this.l.c(e85Var, i3, i4);
        }
        lh3 lh3Var3 = this.s;
        if (lh3Var3 != null && (this.y || z || this.x)) {
            lh3Var3.release();
            this.s = null;
        } else {
            lh3Var = lh3Var3;
        }
        if (lh3Var == null) {
            dyb dybVar2 = this.z;
            if (dybVar2 == null) {
                i5 = 0;
            } else {
                i5 = dybVar2.d;
            }
            ?? nz5Var = new nz5(4);
            nz5Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                nz5Var.c(new naa(f));
            }
            nz5Var.c(x19.h(i3, i4));
            lh3 j = lh3.j(this.a, nz5Var.g(), this.c, rp2Var, 0);
            h4b b2 = a1e.b(j.i, this.q, this.r);
            dyb dybVar3 = this.z;
            if (dybVar3 != null) {
                if (b2.a == dybVar3.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nif.q(z2);
                if (b2.b == dybVar3.c) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                nif.q(z3);
            }
            this.s = j;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    public final void i(e85 e85Var, l85 l85Var, long j, long j2) {
        long j3;
        mp4 mp4Var;
        l85 l85Var2;
        boolean z;
        int i = (j2 > (-2L) ? 1 : (j2 == (-2L) ? 0 : -1));
        try {
        } catch (kyc e) {
            e = e;
        } catch (n85 e2) {
            e = e2;
        }
        if (i != 0) {
            try {
            } catch (kyc e3) {
                e = e3;
                mp4Var = this;
                this = l85Var;
                j3 = j;
                mp4Var.i.execute(new ei2(mp4Var, e, j3, (byte) 23));
                l85Var2 = this;
                mp4Var.u.g0(l85Var2);
                return;
            } catch (n85 e4) {
                e = e4;
                mp4Var = this;
                this = l85Var;
                j3 = j;
                mp4Var.i.execute(new ei2(mp4Var, e, j3, (byte) 23));
                l85Var2 = this;
                mp4Var.u.g0(l85Var2);
                return;
            }
            if (h(e85Var, l85Var.c, l85Var.d)) {
                long j4 = this.A;
                if (j4 != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || j == j4) {
                    if (this.z != null) {
                        mp4Var = this;
                        j3 = j;
                        try {
                            mp4Var.j(l85Var, j3, j2);
                            l85Var2 = l85Var;
                        } catch (kyc | n85 e5) {
                            e = e5;
                            this = l85Var;
                            mp4Var.i.execute(new ei2(mp4Var, e, j3, (byte) 23));
                            l85Var2 = this;
                            mp4Var.u.g0(l85Var2);
                            return;
                        }
                    } else {
                        mp4Var = this;
                        l85 l85Var3 = l85Var;
                        l85Var2 = l85Var3;
                        if (mp4Var.o != null) {
                            mp4Var.k(l85Var3, j);
                            l85Var2 = l85Var3;
                        }
                    }
                    mp4Var.u.g0(l85Var2);
                    return;
                }
            }
        }
        this.u.g0(l85Var);
        if (i == 0) {
            pp2 pp2Var = this.w;
            pp2Var.getClass();
            yq9 yq9Var = (yq9) pp2Var.e;
            if (yq9Var != null) {
                yq9Var.j(j);
            }
        }
    }

    public final void j(l85 l85Var, long j, long j2) {
        boolean z;
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        dyb dybVar = this.z;
        dybVar.getClass();
        lh3 lh3Var = this.s;
        lh3Var.getClass();
        int i = dybVar.b;
        int i2 = dybVar.c;
        EGLDisplay eGLDisplay = this.d;
        c0e.m(eGLDisplay, this.e, eGLSurface, i, i2);
        c0e.f();
        lh3Var.h(l85Var.a, j);
        if (j2 == -3) {
            if (j != -9223372036854775807L) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        pp2 pp2Var = this.w;
        pp2Var.getClass();
        yq9 yq9Var = (yq9) pp2Var.e;
        if (yq9Var != null) {
            yq9Var.j(j);
        }
        nd3.c();
    }

    public final void k(l85 l85Var, long j) {
        l85 f = this.l.f();
        this.m.b(j);
        c0e.n(f.b, f.c, f.d);
        c0e.f();
        lh3 lh3Var = this.s;
        lh3Var.getClass();
        lh3Var.h(l85Var.a, j);
        this.n.b(c0e.j());
        rh rhVar = this.o;
        rhVar.getClass();
        uv7 uv7Var = (uv7) rhVar.c;
        int i = rhVar.b;
        nd3.c();
        mi3 mi3Var = uv7Var.o;
        mi3Var.getClass();
        rp2 rp2Var = uv7Var.b;
        synchronized (mi3Var) {
            nif.q(ovc.l(mi3Var.f, i));
            li3 li3Var = (li3) mi3Var.f.get(i);
            nif.q(!li3Var.b);
            nif.p("HDR input is not supported.", !rp2.h(rp2Var));
            rp2 rp2Var2 = mi3Var.l;
            if (rp2Var2 == null) {
                mi3Var.l = rp2Var;
                rp2Var2 = rp2Var;
            }
            nif.p("Mixing different ColorInfos is not supported.", rp2Var2.equals(rp2Var));
            pac pacVar = new pac(f, j);
            mi3Var.k.getClass();
            li3Var.a.add(new ki3(this, pacVar, new pvf((byte) 29)));
            if (i == mi3Var.o) {
                mi3Var.d();
            } else {
                mi3Var.e(li3Var);
            }
            mi3Var.e.f(new ii3(mi3Var, (byte) 1), true);
        }
    }

    @Override
    public final void release() {
        this.h.h();
        lh3 lh3Var = this.s;
        if (lh3Var != null) {
            lh3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                c0e.l(this.d, this.B);
                c0e.d();
            } catch (n85 e) {
                throw new kyc(e);
            }
        } finally {
            this.B = null;
        }
    }
}
