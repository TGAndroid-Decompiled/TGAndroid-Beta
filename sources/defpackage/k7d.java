package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class k7d implements h7d, g7d, x5d {
    public y5d E;
    public View F;
    public int G;
    public int H;
    public final e94 a;
    public final ygc b = new ygc(0.0f);
    public final zgc c = new zgc();
    public final zgc d = new zgc();
    public final pn e = new pn((int[]) null);
    public final sk4 f;
    public final Runnable h;
    public boolean n;
    public a7d r;
    public byte s;
    public int w;
    public int x;
    public final j7d y;

    public k7d(Runnable runnable) {
        i7d i7dVar = new i7d(this, (byte) 0);
        ?? obj = new Object();
        obj.c = wz5.a;
        obj.d = new ub5(obj, (byte) 21);
        obj.b = i7dVar;
        Typeface typeface = hl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new j7d(this, (byte) 0);
        this.h = runnable;
        this.a = new e94(0, new ylc(this, runnable, (byte) 3), hb.w, 250L);
    }

    @Override
    public final void O() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new j7d(this, (byte) 1));
        }
    }

    @Override
    public final View Q() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        pn pnVar = this.e;
        if (!z2 && z) {
            this.n = true;
            pnVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            pnVar.e();
        }
    }

    public final float c() {
        y5d y5dVar = this.E;
        zgc zgcVar = this.d;
        if (y5dVar != null && this.H > 0) {
            return Math.max(this.G, zgcVar.d.a);
        }
        return zgcVar.d.a;
    }

    public final float d() {
        y5d y5dVar = this.E;
        zgc zgcVar = this.c;
        if (y5dVar != null && this.H > 0) {
            return Math.max(this.G, zgcVar.d.a);
        }
        return zgcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final os5 f(int i) {
        a7d a7dVar = this.r;
        if (a7dVar != null) {
            return a7dVar.a.f(i);
        }
        return os5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        hl.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + hl.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            j7d j7dVar = this.y;
            hl.r(j7dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                hl.e3(j7dVar, 1000L);
            }
        }
    }

    public final void j(a7d a7dVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(a7dVar, z);
    }

    public final void k(a7d a7dVar, boolean z) {
        os5 os5Var;
        os5 os5Var2;
        boolean z2;
        wz5 wz5Var;
        float f;
        int i;
        e94 e94Var;
        float f2;
        a7d b = b(a7dVar);
        this.r = b;
        if (b != null) {
            x6d x6dVar = b.a;
            os5Var = os5.a(x6dVar.f(647), x6dVar.g(647));
            os5Var2 = x6dVar.f(8);
        } else {
            os5Var = os5.e;
            os5Var2 = os5Var;
        }
        sk4 sk4Var = this.f;
        wz5 wz5Var2 = (wz5) sk4Var.c;
        if (os5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                wz5Var = wz5.d;
            } else {
                wz5Var = wz5.a;
            }
        } else if (z2) {
            wz5Var = wz5.c;
        } else {
            wz5Var = wz5.b;
        }
        if (wz5Var2 != wz5Var) {
            sk4Var.a(wz5Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && os5Var2.d > 0) {
            this.w = 0;
        }
        os5 a = os5.a(os5Var2, os5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        os5 a2 = os5.a(os5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        e94 e94Var2 = this.a;
        zgc zgcVar = this.d;
        zgc zgcVar2 = this.c;
        ygc ygcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!ygcVar.b(f)) {
                e94Var = e94Var2;
                i = i7;
                if (!zgcVar2.b(i9, i8, i7, i6) && !zgcVar.b(i4, i3, i2, i5)) {
                    if (wz5Var2 != wz5Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                e94Var = e94Var2;
            }
            e94Var.b();
            ygcVar.c(false);
            zgcVar2.c(false);
            zgcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ygcVar.c = f2;
            zgcVar2.e(i9, i8, i, i6);
            zgcVar.e(i4, i3, i2, i5);
            e94 e94Var3 = e94Var;
            e94Var3.c(0.0f);
            e94Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            e94Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            ygcVar.d(f3);
            zgcVar2.d(i9, i8, i7, i6);
            zgcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void o(a7d a7dVar) {
        int i;
        a7d b = b(a7dVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.G = i;
        this.h.run();
    }

    @Override
    public final void v() {
        this.H++;
    }

    public a7d b(a7d a7dVar) {
        return a7dVar;
    }
}
