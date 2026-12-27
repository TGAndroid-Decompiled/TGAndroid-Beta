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
public final class rj3 implements jke {
    public static final int z = 0;
    public final Context b;
    public final h95 c;
    public final boolean d;
    public final EGLDisplay e;
    public final s26 f;
    public final fke g;
    public final ike h;
    public final Executor i;
    public final boolean j;
    public final jq4 k;
    public final fw2 m;
    public final fw2 n;
    public qj3 o;
    public qj3 p;
    public boolean q;
    public final lq2 t;
    public final ks9 v;
    public volatile j05 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final le3 u = le3.b;
    public final ArrayList l = new ArrayList();

    static {
        m67.a("media3.effect");
    }

    public rj3(Context context, h95 h95Var, boolean z2, EGLDisplay eGLDisplay, s26 s26Var, fke fkeVar, ike ikeVar, Executor executor, jq4 jq4Var, boolean z3, lq2 lq2Var, ks9 ks9Var) {
        this.b = context;
        this.c = h95Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = s26Var;
        this.g = fkeVar;
        this.h = ikeVar;
        this.i = executor;
        this.j = z3;
        this.t = lq2Var;
        this.v = ks9Var;
        this.k = jq4Var;
        fw2 fw2Var = new fw2();
        this.m = fw2Var;
        fw2Var.e();
        fw2 fw2Var2 = new fw2();
        this.n = fw2Var2;
        fw2Var2.e();
        jq2 jq2Var = new jq2((byte) 5, this, executor, ikeVar, fkeVar, ks9Var, false);
        jq4Var.h.h();
        jq4Var.w = jq2Var;
    }

    public static void a(h95 h95Var, tq9 tq9Var, jq4 jq4Var, fke fkeVar, ike ikeVar, Executor executor) {
        ArrayList arrayList = new ArrayList(tq9Var);
        arrayList.add(jq4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            n95 n95Var = (n95) arrayList.get(i);
            i++;
            n95 n95Var2 = (n95) arrayList.get(i);
            ta7 ta7Var = new ta7(h95Var, n95Var, n95Var2, fkeVar);
            n95Var.f(ta7Var);
            n95Var.e(executor, new jj3(ikeVar, (byte) 0));
            n95Var2.g(ta7Var);
        }
    }

    public static defpackage.tq9 d(android.content.Context r10, defpackage.tq9 r11, defpackage.lq2 r12, defpackage.jq4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj3.d(android.content.Context, tq9, lq2, jq4):tq9");
    }

    public final void b(defpackage.qj3 r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj3.b(qj3, boolean):void");
    }

    public final void c() {
        qj3 qj3Var;
        this.g.h();
        synchronized (this.s) {
            qj3Var = this.p;
            if (qj3Var != null) {
                this.p = null;
            } else {
                qj3Var = null;
            }
        }
        if (qj3Var != null) {
            b(qj3Var, false);
        }
    }

    public final void e() {
        boolean z2;
        try {
            this.n.a();
            this.x = false;
            kv2 kv2Var = (kv2) this.f.j;
            if (kv2Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
            kv2Var.getClass();
            kv2Var.d();
            this.g.a();
            kv2Var.m();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            mj3 mj3Var = new mj3(countDownLatch, (byte) 0);
            synchronized (kv2Var.b) {
                kv2Var.c = mj3Var;
            }
            fke fkeVar = this.g;
            final jq4 jq4Var = this.k;
            Objects.requireNonNull(jq4Var);
            fkeVar.f(new eke() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    jq4 jq4Var2 = jq4Var;
                    switch (b) {
                        case 0:
                            jq4Var2.flush();
                            return;
                        default:
                            qi qiVar = jq4Var2.o;
                            oqd oqdVar = jq4Var2.l;
                            if (qiVar != null) {
                                ArrayDeque arrayDeque = oqdVar.a;
                                ArrayDeque arrayDeque2 = oqdVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                m25 m25Var = jq4Var2.m;
                                int i = 0;
                                m25Var.a = 0;
                                m25Var.b = -1;
                                m25Var.c = 0;
                                m25 m25Var2 = jq4Var2.n;
                                m25Var2.a = 0;
                                m25Var2.b = -1;
                                m25Var2.c = 0;
                                while (true) {
                                    if (jq4Var2.o == null) {
                                        d = 1;
                                    } else {
                                        d = oqdVar.d();
                                    }
                                    if (i < d) {
                                        jq4Var2.u.C();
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
            kv2Var.o(null);
            fke fkeVar2 = this.g;
            final jq4 jq4Var2 = this.k;
            Objects.requireNonNull(jq4Var2);
            fkeVar2.c(new eke() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    jq4 jq4Var22 = jq4Var2;
                    switch (b) {
                        case 0:
                            jq4Var22.flush();
                            return;
                        default:
                            qi qiVar = jq4Var22.o;
                            oqd oqdVar = jq4Var22.l;
                            if (qiVar != null) {
                                ArrayDeque arrayDeque = oqdVar.a;
                                ArrayDeque arrayDeque2 = oqdVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                m25 m25Var = jq4Var22.m;
                                int i = 0;
                                m25Var.a = 0;
                                m25Var.b = -1;
                                m25Var.c = 0;
                                m25 m25Var2 = jq4Var22.n;
                                m25Var2.a = 0;
                                m25Var2.b = -1;
                                m25Var2.c = 0;
                                while (true) {
                                    if (jq4Var22.o == null) {
                                        d = 1;
                                    } else {
                                        d = oqdVar.d();
                                    }
                                    if (i < d) {
                                        jq4Var22.u.C();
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
            this.g.c(new kj3(this, (byte) 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new lj3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, by2 by2Var) {
        boolean z2;
        i4h.q(!this.x);
        fw2 fw2Var = this.m;
        synchronized (fw2Var) {
            z2 = fw2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (lq2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            i4h.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        j05 j05Var = this.w;
        j05Var.getClass();
        kv2 kv2Var = (kv2) this.f.j;
        kv2Var.getClass();
        kv2Var.i(bitmap, j05Var, by2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        i4h.q(!this.x);
        i4h.l(this.w, "registerInputStream must be called before registering input frames");
        fw2 fw2Var = this.m;
        synchronized (fw2Var) {
            z2 = fw2Var.b;
        }
        if (z2 && !this.y) {
            kv2 kv2Var = (kv2) this.f.j;
            kv2Var.getClass();
            kv2Var.k(this.w);
            return true;
        }
        return false;
    }

    public final void h(int i, long j, cx4 cx4Var, List list) {
        cx4 cx4Var2;
        if (!this.y) {
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                po6.j(String.valueOf(i));
                return;
            }
            int i2 = cx4Var.A;
            je3.b();
            float f = cx4Var.I;
            if (f > 1.0f) {
                bx4 a = cx4Var.a();
                a.z = (int) (cx4Var.A * f);
                a.H = 1.0f;
                cx4Var2 = new cx4(a);
            } else if (f < 1.0f) {
                bx4 a2 = cx4Var.a();
                a2.A = (int) (cx4Var.B / f);
                a2.H = 1.0f;
                cx4Var2 = new cx4(a2);
            } else {
                cx4Var2 = cx4Var;
            }
            this.w = new j05(cx4Var2, j);
            try {
                this.m.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.i.execute(new lj3(this, e, (byte) 0));
            }
            synchronized (this.s) {
                qj3 qj3Var = new qj3(i, j, cx4Var, list);
                if (!this.q) {
                    this.q = true;
                    this.m.d();
                    this.g.f(new eh1(this, qj3Var, (byte) 1), true);
                } else {
                    this.p = qj3Var;
                    this.m.d();
                    kv2 kv2Var = (kv2) this.f.j;
                    kv2Var.getClass();
                    kv2Var.s();
                }
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new kj3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            oga.r(e);
        }
    }

    public final void j(yzb yzbVar) {
        jq4 jq4Var = this.k;
        jq4Var.getClass();
        try {
            jq4Var.h.c(new eh1(jq4Var, yzbVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            jq4Var.i.execute(new en4(jq4Var, e, (byte) 9));
        }
    }

    public final void k() {
        je3.c();
        i4h.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        kv2 kv2Var = (kv2) this.f.j;
        kv2Var.getClass();
        kv2Var.s();
    }
}
