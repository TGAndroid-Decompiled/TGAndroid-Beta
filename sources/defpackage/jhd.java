package defpackage;

import android.view.View;
public class jhd implements hhd, ghd, xfd {
    public yfd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ob4 a;
    public final nqc b = new nqc(0.0f);
    public final oqc c = new oqc();
    public final oqc d = new oqc();
    public final qo e = new qo(new int[]{xw7.C});
    public final ln4 f;
    public final Runnable h;
    public boolean n;
    public bhd r;
    public byte s;
    public int w;
    public int x;
    public final ihd y;

    public jhd(Runnable runnable) {
        wxc wxcVar = new wxc(this, (byte) 6);
        ?? obj = new Object();
        obj.c = s46.a;
        obj.d = new ya5(obj, (byte) 27);
        obj.b = wxcVar;
        obj.a = bm.x0() * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new ihd(this, (byte) 0);
        this.h = runnable;
        this.a = new ob4(0, new zob(this, runnable, (byte) 8), kb.w, 250L);
    }

    @Override
    public final void P() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new ihd(this, (byte) 1));
        }
    }

    @Override
    public final View R() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        qo qoVar = this.e;
        if (!z2 && z) {
            this.n = true;
            qoVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            qoVar.e();
        }
    }

    public final float c() {
        yfd yfdVar = this.E;
        oqc oqcVar = this.d;
        if (yfdVar != null && this.H > 0) {
            return Math.max(this.G, oqcVar.d.a);
        }
        return oqcVar.d.a;
    }

    public final float d() {
        yfd yfdVar = this.E;
        oqc oqcVar = this.c;
        if (yfdVar != null && this.H > 0) {
            return Math.max(this.G, oqcVar.d.a);
        }
        return oqcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final hx5 f(int i) {
        bhd bhdVar = this.r;
        if (bhdVar != null) {
            return bhdVar.a.f(i);
        }
        return hx5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        bm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + bm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            ihd ihdVar = this.y;
            bm.r(ihdVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                bm.h3(ihdVar, 1000L);
            }
        }
    }

    public final void j(bhd bhdVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(bhdVar, z);
    }

    public final void k(bhd bhdVar, boolean z) {
        hx5 hx5Var;
        hx5 hx5Var2;
        boolean z2;
        s46 s46Var;
        float f;
        int i;
        ob4 ob4Var;
        float f2;
        bhd b = b(bhdVar);
        this.r = b;
        if (b != null) {
            ygd ygdVar = b.a;
            hx5Var = hx5.a(ygdVar.f(647), ygdVar.g(647));
            hx5Var2 = ygdVar.f(8);
        } else {
            hx5Var = hx5.e;
            hx5Var2 = hx5Var;
        }
        ln4 ln4Var = this.f;
        s46 s46Var2 = (s46) ln4Var.c;
        if (hx5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                s46Var = s46.d;
            } else {
                s46Var = s46.a;
            }
        } else if (z2) {
            s46Var = s46.c;
        } else {
            s46Var = s46.b;
        }
        if (s46Var2 != s46Var) {
            ln4Var.a(s46Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && hx5Var2.d > 0) {
            this.w = 0;
        }
        hx5 a = hx5.a(hx5Var2, hx5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        hx5 a2 = hx5.a(hx5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ob4 ob4Var2 = this.a;
        oqc oqcVar = this.d;
        oqc oqcVar2 = this.c;
        nqc nqcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!nqcVar.b(f)) {
                ob4Var = ob4Var2;
                i = i7;
                if (!oqcVar2.b(i9, i8, i7, i6) && !oqcVar.b(i4, i3, i2, i5)) {
                    if (s46Var2 != s46Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                ob4Var = ob4Var2;
            }
            ob4Var.b();
            nqcVar.c(false);
            oqcVar2.c(false);
            oqcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            nqcVar.c = f2;
            oqcVar2.e(i9, i8, i, i6);
            oqcVar.e(i4, i3, i2, i5);
            ob4 ob4Var3 = ob4Var;
            ob4Var3.c(0.0f);
            ob4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            ob4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            nqcVar.d(f3);
            oqcVar2.d(i9, i8, i7, i6);
            oqcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(bhd bhdVar) {
        int i;
        bhd b = b(bhdVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.G = i;
        this.h.run();
    }

    @Override
    public final void w() {
        this.H++;
    }

    public bhd b(bhd bhdVar) {
        return bhdVar;
    }
}
