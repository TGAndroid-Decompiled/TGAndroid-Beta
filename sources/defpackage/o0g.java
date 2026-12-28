package defpackage;

import android.view.View;
public class o0g implements m0g, l0g, dzf {
    public ezf H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final lc4 a;
    public final o8f b = new o8f(0.0f);
    public final p8f c = new p8f();
    public final p8f d = new p8f();
    public final cp e = new cp(new int[]{yv7.C});
    public final jo4 f;
    public final Runnable h;
    public boolean n;
    public g0g r;
    public byte s;
    public int w;
    public int x;
    public final n0g y;

    public o0g(Runnable runnable) {
        tkf tkfVar = new tkf(this, (byte) 4);
        ?? obj = new Object();
        obj.c = o46.a;
        obj.d = new xy5(obj, (byte) 5);
        obj.b = tkfVar;
        obj.a = nm.x0() * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new n0g(this, (byte) 0);
        this.h = runnable;
        this.a = new lc4(0, new cj9(this, runnable, (byte) 17), ib.w, 250L);
    }

    @Override
    public final void W() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new n0g(this, (byte) 1));
        }
    }

    @Override
    public final View Y() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        cp cpVar = this.e;
        if (!z2 && z) {
            this.n = true;
            cpVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            cpVar.e();
        }
    }

    public final float c() {
        ezf ezfVar = this.H;
        p8f p8fVar = this.d;
        if (ezfVar != null && this.K > 0) {
            return Math.max(this.J, p8fVar.d.a);
        }
        return p8fVar.d.a;
    }

    public final float d() {
        ezf ezfVar = this.H;
        p8f p8fVar = this.c;
        if (ezfVar != null && this.K > 0) {
            return Math.max(this.J, p8fVar.d.a);
        }
        return p8fVar.d.a;
    }

    public final int e() {
        if (this.H != null && this.K > 0) {
            return Math.max(this.J, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final dx5 f(int i) {
        g0g g0gVar = this.r;
        if (g0gVar != null) {
            return g0gVar.a.f(i);
        }
        return dx5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        nm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + nm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            n0g n0gVar = this.y;
            nm.r(n0gVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                nm.i3(n0gVar, 1000L);
            }
        }
    }

    public final void j(g0g g0gVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(g0gVar, z);
    }

    public final void k(g0g g0gVar, boolean z) {
        dx5 dx5Var;
        dx5 dx5Var2;
        boolean z2;
        o46 o46Var;
        float f;
        int i;
        lc4 lc4Var;
        float f2;
        g0g b = b(g0gVar);
        this.r = b;
        if (b != null) {
            d0g d0gVar = b.a;
            dx5Var = dx5.a(d0gVar.f(647), d0gVar.g(647));
            dx5Var2 = d0gVar.f(8);
        } else {
            dx5Var = dx5.e;
            dx5Var2 = dx5Var;
        }
        jo4 jo4Var = this.f;
        o46 o46Var2 = (o46) jo4Var.c;
        if (dx5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                o46Var = o46.d;
            } else {
                o46Var = o46.a;
            }
        } else if (z2) {
            o46Var = o46.c;
        } else {
            o46Var = o46.b;
        }
        if (o46Var2 != o46Var) {
            jo4Var.a(o46Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && dx5Var2.d > 0) {
            this.w = 0;
        }
        dx5 a = dx5.a(dx5Var2, dx5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        dx5 a2 = dx5.a(dx5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        lc4 lc4Var2 = this.a;
        p8f p8fVar = this.d;
        p8f p8fVar2 = this.c;
        o8f o8fVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!o8fVar.b(f)) {
                lc4Var = lc4Var2;
                i = i7;
                if (!p8fVar2.b(i9, i8, i7, i6) && !p8fVar.b(i4, i3, i2, i5)) {
                    if (o46Var2 != o46Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                lc4Var = lc4Var2;
            }
            lc4Var.b();
            o8fVar.c(false);
            p8fVar2.c(false);
            p8fVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            o8fVar.c = f2;
            p8fVar2.e(i9, i8, i, i6);
            p8fVar.e(i4, i3, i2, i5);
            lc4 lc4Var3 = lc4Var;
            lc4Var3.c(0.0f);
            lc4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            lc4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            o8fVar.d(f3);
            p8fVar2.d(i9, i8, i7, i6);
            p8fVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void r(g0g g0gVar) {
        int i;
        g0g b = b(g0gVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.J = i;
        this.h.run();
    }

    @Override
    public final void z() {
        this.K++;
    }

    public g0g b(g0g g0gVar) {
        return g0gVar;
    }
}
