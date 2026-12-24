package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLDisplay;
import android.os.Build;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
public final class ak3 implements e1d {
    public static final int z = 0;
    public final Context b;
    public final n95 c;
    public final boolean d;
    public final EGLDisplay e;
    public final a36 f;
    public final a1d g;
    public final d1d h;
    public final Executor i;
    public final boolean j;
    public final sq4 k;
    public final nw2 m;
    public final nw2 n;
    public zj3 o;
    public zj3 p;
    public boolean q;
    public final tq2 t;
    public final qs9 v;
    public volatile p05 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final te3 u = te3.b;
    public final ArrayList l = new ArrayList();

    static {
        t67.a("media3.effect");
    }

    public ak3(Context context, n95 n95Var, boolean z2, EGLDisplay eGLDisplay, a36 a36Var, a1d a1dVar, d1d d1dVar, Executor executor, sq4 sq4Var, boolean z3, tq2 tq2Var, qs9 qs9Var) {
        this.b = context;
        this.c = n95Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = a36Var;
        this.g = a1dVar;
        this.h = d1dVar;
        this.i = executor;
        this.j = z3;
        this.t = tq2Var;
        this.v = qs9Var;
        this.k = sq4Var;
        nw2 nw2Var = new nw2();
        this.m = nw2Var;
        nw2Var.e();
        nw2 nw2Var2 = new nw2();
        this.n = nw2Var2;
        nw2Var2.e();
        rq2 rq2Var = new rq2((byte) 5, this, executor, d1dVar, a1dVar, qs9Var, false);
        sq4Var.h.h();
        sq4Var.w = rq2Var;
    }

    public static void a(n95 n95Var, zq9 zq9Var, sq4 sq4Var, a1d a1dVar, d1d d1dVar, Executor executor) {
        ArrayList arrayList = new ArrayList(zq9Var);
        arrayList.add(sq4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            t95 t95Var = (t95) arrayList.get(i);
            i++;
            t95 t95Var2 = (t95) arrayList.get(i);
            bb7 bb7Var = new bb7(n95Var, t95Var, t95Var2, a1dVar);
            t95Var.f(bb7Var);
            t95Var.e(executor, new sj3(d1dVar, (byte) 0));
            t95Var2.g(bb7Var);
        }
    }

    public static defpackage.zq9 d(android.content.Context r10, defpackage.zq9 r11, defpackage.tq2 r12, defpackage.sq4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak3.d(android.content.Context, zq9, tq2, sq4):zq9");
    }

    public final void b(defpackage.zj3 r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak3.b(zj3, boolean):void");
    }

    public final void c() {
        zj3 zj3Var;
        this.g.h();
        synchronized (this.s) {
            zj3Var = this.p;
            if (zj3Var != null) {
                this.p = null;
            } else {
                zj3Var = null;
            }
        }
        if (zj3Var != null) {
            b(zj3Var, false);
        }
    }

    public final void e() {
        boolean z2;
        try {
            this.n.a();
            this.x = false;
            sv2 sv2Var = (sv2) this.f.j;
            if (sv2Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
            sv2Var.getClass();
            sv2Var.d();
            this.g.a();
            sv2Var.m();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            vj3 vj3Var = new vj3(countDownLatch, (byte) 0);
            synchronized (sv2Var.b) {
                sv2Var.c = vj3Var;
            }
            a1d a1dVar = this.g;
            final sq4 sq4Var = this.k;
            Objects.requireNonNull(sq4Var);
            a1dVar.f(new z0d() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    sq4 sq4Var2 = sq4Var;
                    switch (b) {
                        case 0:
                            sq4Var2.flush();
                            return;
                        default:
                            ri riVar = sq4Var2.o;
                            k7c k7cVar = sq4Var2.l;
                            if (riVar != null) {
                                ArrayDeque arrayDeque = k7cVar.a;
                                ArrayDeque arrayDeque2 = k7cVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                s25 s25Var = sq4Var2.m;
                                int i = 0;
                                s25Var.a = 0;
                                s25Var.b = -1;
                                s25Var.c = 0;
                                s25 s25Var2 = sq4Var2.n;
                                s25Var2.a = 0;
                                s25Var2.b = -1;
                                s25Var2.c = 0;
                                while (true) {
                                    if (sq4Var2.o == null) {
                                        d = 1;
                                    } else {
                                        d = k7cVar.d();
                                    }
                                    if (i < d) {
                                        sq4Var2.u.J();
                                        i++;
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                return;
                            }
                    }
                }
            }, true);
            countDownLatch.await();
            sv2Var.o(null);
            a1d a1dVar2 = this.g;
            final sq4 sq4Var2 = this.k;
            Objects.requireNonNull(sq4Var2);
            a1dVar2.c(new z0d() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    sq4 sq4Var22 = sq4Var2;
                    switch (b) {
                        case 0:
                            sq4Var22.flush();
                            return;
                        default:
                            ri riVar = sq4Var22.o;
                            k7c k7cVar = sq4Var22.l;
                            if (riVar != null) {
                                ArrayDeque arrayDeque = k7cVar.a;
                                ArrayDeque arrayDeque2 = k7cVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                s25 s25Var = sq4Var22.m;
                                int i = 0;
                                s25Var.a = 0;
                                s25Var.b = -1;
                                s25Var.c = 0;
                                s25 s25Var2 = sq4Var22.n;
                                s25Var2.a = 0;
                                s25Var2.b = -1;
                                s25Var2.c = 0;
                                while (true) {
                                    if (sq4Var22.o == null) {
                                        d = 1;
                                    } else {
                                        d = k7cVar.d();
                                    }
                                    if (i < d) {
                                        sq4Var22.u.J();
                                        i++;
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                return;
                            }
                    }
                }
            });
            this.g.c(new tj3(this, (byte) 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new uj3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, jy2 jy2Var) {
        boolean z2;
        alf.q(!this.x);
        nw2 nw2Var = this.m;
        synchronized (nw2Var) {
            z2 = nw2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (tq2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            alf.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        p05 p05Var = this.w;
        p05Var.getClass();
        sv2 sv2Var = (sv2) this.f.j;
        sv2Var.getClass();
        sv2Var.i(bitmap, p05Var, jy2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        alf.q(!this.x);
        alf.l(this.w, "registerInputStream must be called before registering input frames");
        nw2 nw2Var = this.m;
        synchronized (nw2Var) {
            z2 = nw2Var.b;
        }
        if (z2 && !this.y) {
            sv2 sv2Var = (sv2) this.f.j;
            sv2Var.getClass();
            sv2Var.k(this.w);
            return true;
        }
        return false;
    }

    public final void h(int i, long j, ix4 ix4Var, List list) {
        ix4 ix4Var2;
        if (!this.y) {
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                wo6.j(String.valueOf(i));
                return;
            }
            int i2 = ix4Var.A;
            re3.b();
            float f = ix4Var.I;
            if (f > 1.0f) {
                hx4 a = ix4Var.a();
                a.z = (int) (ix4Var.A * f);
                a.H = 1.0f;
                ix4Var2 = new ix4(a);
            } else if (f < 1.0f) {
                hx4 a2 = ix4Var.a();
                a2.A = (int) (ix4Var.B / f);
                a2.H = 1.0f;
                ix4Var2 = new ix4(a2);
            } else {
                ix4Var2 = ix4Var;
            }
            this.w = new p05(ix4Var2, j);
            try {
                this.m.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.i.execute(new uj3(this, e, (byte) 0));
            }
            synchronized (this.s) {
                zj3 zj3Var = new zj3(i, j, ix4Var, list);
                if (!this.q) {
                    this.q = true;
                    this.m.d();
                    this.g.f(new kh1(this, zj3Var, (byte) 1), true);
                } else {
                    this.p = zj3Var;
                    this.m.d();
                    sv2 sv2Var = (sv2) this.f.j;
                    sv2Var.getClass();
                    sv2Var.s();
                }
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new tj3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            vga.q(e);
        }
    }

    public final void j(f0c f0cVar) {
        sq4 sq4Var = this.k;
        sq4Var.getClass();
        try {
            sq4Var.h.c(new kh1(sq4Var, f0cVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            sq4Var.i.execute(new ln4(sq4Var, e, (byte) 9));
        }
    }

    public final void k() {
        re3.c();
        alf.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        sv2 sv2Var = (sv2) this.f.j;
        sv2Var.getClass();
        sv2Var.s();
    }
}
