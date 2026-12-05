package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class cbd implements abd, zad, q9d {
    public r9d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ta4 a;
    public final qkc b = new qkc(0.0f);
    public final rkc c = new rkc();
    public final rkc d = new rkc();
    public final co e = new co((int[]) null);
    public final tm4 f;
    public final Runnable h;
    public boolean n;
    public tad r;
    public byte s;
    public int w;
    public int x;
    public final bbd y;

    public cbd(Runnable runnable) {
        pw9 pw9Var = new pw9(this, (byte) 29);
        ?? obj = new Object();
        obj.c = y16.a;
        obj.d = new xc5(obj, (byte) 24);
        obj.b = pw9Var;
        Typeface typeface = pl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new bbd(this, (byte) 0);
        this.h = runnable;
        this.a = new ta4(0, new dkb(this, runnable, (byte) 8), hb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new bbd(this, (byte) 1));
        }
    }

    @Override
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        co coVar = this.e;
        if (!z2 && z) {
            this.n = true;
            coVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            coVar.e();
        }
    }

    public final float c() {
        r9d r9dVar = this.E;
        rkc rkcVar = this.d;
        if (r9dVar != null && this.H > 0) {
            return Math.max(this.G, rkcVar.d.a);
        }
        return rkcVar.d.a;
    }

    public final float d() {
        r9d r9dVar = this.E;
        rkc rkcVar = this.c;
        if (r9dVar != null && this.H > 0) {
            return Math.max(this.G, rkcVar.d.a);
        }
        return rkcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final nu5 f(int i) {
        tad tadVar = this.r;
        if (tadVar != null) {
            return tadVar.a.f(i);
        }
        return nu5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        pl.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + pl.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            bbd bbdVar = this.y;
            pl.r(bbdVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                pl.f3(bbdVar, 1000L);
            }
        }
    }

    public final void j(tad tadVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(tadVar, z);
    }

    public final void k(tad tadVar, boolean z) {
        nu5 nu5Var;
        nu5 nu5Var2;
        boolean z2;
        y16 y16Var;
        float f;
        int i;
        ta4 ta4Var;
        float f2;
        tad b = b(tadVar);
        this.r = b;
        if (b != null) {
            qad qadVar = b.a;
            nu5Var = nu5.a(qadVar.f(647), qadVar.g(647));
            nu5Var2 = qadVar.f(8);
        } else {
            nu5Var = nu5.e;
            nu5Var2 = nu5Var;
        }
        tm4 tm4Var = this.f;
        y16 y16Var2 = (y16) tm4Var.c;
        if (nu5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                y16Var = y16.d;
            } else {
                y16Var = y16.a;
            }
        } else if (z2) {
            y16Var = y16.c;
        } else {
            y16Var = y16.b;
        }
        if (y16Var2 != y16Var) {
            tm4Var.a(y16Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && nu5Var2.d > 0) {
            this.w = 0;
        }
        nu5 a = nu5.a(nu5Var2, nu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        nu5 a2 = nu5.a(nu5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ta4 ta4Var2 = this.a;
        rkc rkcVar = this.d;
        rkc rkcVar2 = this.c;
        qkc qkcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!qkcVar.b(f)) {
                ta4Var = ta4Var2;
                i = i7;
                if (!rkcVar2.b(i9, i8, i7, i6) && !rkcVar.b(i4, i3, i2, i5)) {
                    if (y16Var2 != y16Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                ta4Var = ta4Var2;
            }
            ta4Var.b();
            qkcVar.c(false);
            rkcVar2.c(false);
            rkcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            qkcVar.c = f2;
            rkcVar2.e(i9, i8, i, i6);
            rkcVar.e(i4, i3, i2, i5);
            ta4 ta4Var3 = ta4Var;
            ta4Var3.c(0.0f);
            ta4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            ta4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            qkcVar.d(f3);
            rkcVar2.d(i9, i8, i7, i6);
            rkcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(tad tadVar) {
        int i;
        tad b = b(tadVar);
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

    public tad b(tad tadVar) {
        return tadVar;
    }
}
