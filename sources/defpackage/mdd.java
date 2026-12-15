package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class mdd implements kdd, jdd, bcd {
    public ccd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ob4 a;
    public final bnc b = new bnc(0.0f);
    public final cnc c = new cnc();
    public final cnc d = new cnc();
    public final qo e = new qo(new int[]{ov7.C});
    public final mn4 f;
    public final Runnable h;
    public boolean n;
    public edd r;
    public byte s;
    public int w;
    public int x;
    public final ldd y;

    public mdd(Runnable runnable) {
        x7d x7dVar = new x7d(this, (byte) 1);
        ?? obj = new Object();
        obj.c = c46.a;
        obj.d = new ub5(obj, (byte) 27);
        obj.b = x7dVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new ldd(this, (byte) 0);
        this.h = runnable;
        this.a = new ob4(0, new bza(this, runnable, false, (byte) 9), kb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new ldd(this, (byte) 1));
        }
    }

    @Override
    public final View S() {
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
        ccd ccdVar = this.E;
        cnc cncVar = this.d;
        if (ccdVar != null && this.H > 0) {
            return Math.max(this.G, cncVar.d.a);
        }
        return cncVar.d.a;
    }

    public final float d() {
        ccd ccdVar = this.E;
        cnc cncVar = this.c;
        if (ccdVar != null && this.H > 0) {
            return Math.max(this.G, cncVar.d.a);
        }
        return cncVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final sw5 f(int i) {
        edd eddVar = this.r;
        if (eddVar != null) {
            return eddVar.a.f(i);
        }
        return sw5.e;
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
            ldd lddVar = this.y;
            bm.r(lddVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                bm.g3(lddVar, 1000L);
            }
        }
    }

    public final void j(edd eddVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(eddVar, z);
    }

    public final void k(edd eddVar, boolean z) {
        sw5 sw5Var;
        sw5 sw5Var2;
        boolean z2;
        c46 c46Var;
        float f;
        int i;
        ob4 ob4Var;
        float f2;
        edd b = b(eddVar);
        this.r = b;
        if (b != null) {
            bdd bddVar = b.a;
            sw5Var = sw5.a(bddVar.f(647), bddVar.g(647));
            sw5Var2 = bddVar.f(8);
        } else {
            sw5Var = sw5.e;
            sw5Var2 = sw5Var;
        }
        mn4 mn4Var = this.f;
        c46 c46Var2 = (c46) mn4Var.c;
        if (sw5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                c46Var = c46.d;
            } else {
                c46Var = c46.a;
            }
        } else if (z2) {
            c46Var = c46.c;
        } else {
            c46Var = c46.b;
        }
        if (c46Var2 != c46Var) {
            mn4Var.a(c46Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && sw5Var2.d > 0) {
            this.w = 0;
        }
        sw5 a = sw5.a(sw5Var2, sw5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        sw5 a2 = sw5.a(sw5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ob4 ob4Var2 = this.a;
        cnc cncVar = this.d;
        cnc cncVar2 = this.c;
        bnc bncVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!bncVar.b(f)) {
                ob4Var = ob4Var2;
                i = i7;
                if (!cncVar2.b(i9, i8, i7, i6) && !cncVar.b(i4, i3, i2, i5)) {
                    if (c46Var2 != c46Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                ob4Var = ob4Var2;
            }
            ob4Var.b();
            bncVar.c(false);
            cncVar2.c(false);
            cncVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            bncVar.c = f2;
            cncVar2.e(i9, i8, i, i6);
            cncVar.e(i4, i3, i2, i5);
            ob4 ob4Var3 = ob4Var;
            ob4Var3.c(0.0f);
            ob4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            ob4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            bncVar.d(f3);
            cncVar2.d(i9, i8, i7, i6);
            cncVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(edd eddVar) {
        int i;
        edd b = b(eddVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.G = i;
        this.h.run();
    }

    @Override
    public final void x() {
        this.H++;
    }

    public edd b(edd eddVar) {
        return eddVar;
    }
}
