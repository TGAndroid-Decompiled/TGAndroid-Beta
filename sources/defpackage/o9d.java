package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class o9d implements l9d, k9d, b8d {
    public c8d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ua4 a;
    public final bjc b = new bjc(0.0f);
    public final cjc c = new cjc();
    public final cjc d = new cjc();
    public final bo e = new bo((int[]) null);
    public final km4 f;
    public final Runnable h;
    public boolean n;
    public e9d r;
    public byte s;
    public int w;
    public int x;
    public final n9d y;

    public o9d(Runnable runnable) {
        m9d m9dVar = new m9d(this, (byte) 0);
        ?? obj = new Object();
        obj.c = o16.a;
        obj.d = new rc5(obj, (byte) 23);
        obj.b = m9dVar;
        Typeface typeface = ol.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new n9d(this, (byte) 0);
        this.h = runnable;
        this.a = new ua4(0, new qib(this, runnable, (byte) 8), hb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new n9d(this, (byte) 1));
        }
    }

    @Override
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        bo boVar = this.e;
        if (!z2 && z) {
            this.n = true;
            boVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            boVar.e();
        }
    }

    public final float c() {
        c8d c8dVar = this.E;
        cjc cjcVar = this.d;
        if (c8dVar != null && this.H > 0) {
            return Math.max(this.G, cjcVar.d.a);
        }
        return cjcVar.d.a;
    }

    public final float d() {
        c8d c8dVar = this.E;
        cjc cjcVar = this.c;
        if (c8dVar != null && this.H > 0) {
            return Math.max(this.G, cjcVar.d.a);
        }
        return cjcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final fu5 f(int i) {
        e9d e9dVar = this.r;
        if (e9dVar != null) {
            return e9dVar.a.f(i);
        }
        return fu5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        ol.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + ol.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            n9d n9dVar = this.y;
            ol.r(n9dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                ol.e3(n9dVar, 1000L);
            }
        }
    }

    public final void j(e9d e9dVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(e9dVar, z);
    }

    public final void k(e9d e9dVar, boolean z) {
        fu5 fu5Var;
        fu5 fu5Var2;
        boolean z2;
        o16 o16Var;
        float f;
        int i;
        ua4 ua4Var;
        float f2;
        e9d b = b(e9dVar);
        this.r = b;
        if (b != null) {
            b9d b9dVar = b.a;
            fu5Var = fu5.a(b9dVar.f(647), b9dVar.g(647));
            fu5Var2 = b9dVar.f(8);
        } else {
            fu5Var = fu5.e;
            fu5Var2 = fu5Var;
        }
        km4 km4Var = this.f;
        o16 o16Var2 = (o16) km4Var.c;
        if (fu5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                o16Var = o16.d;
            } else {
                o16Var = o16.a;
            }
        } else if (z2) {
            o16Var = o16.c;
        } else {
            o16Var = o16.b;
        }
        if (o16Var2 != o16Var) {
            km4Var.a(o16Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && fu5Var2.d > 0) {
            this.w = 0;
        }
        fu5 a = fu5.a(fu5Var2, fu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        fu5 a2 = fu5.a(fu5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ua4 ua4Var2 = this.a;
        cjc cjcVar = this.d;
        cjc cjcVar2 = this.c;
        bjc bjcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!bjcVar.b(f)) {
                ua4Var = ua4Var2;
                i = i7;
                if (!cjcVar2.b(i9, i8, i7, i6) && !cjcVar.b(i4, i3, i2, i5)) {
                    if (o16Var2 != o16Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                ua4Var = ua4Var2;
            }
            ua4Var.b();
            bjcVar.c(false);
            cjcVar2.c(false);
            cjcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            bjcVar.c = f2;
            cjcVar2.e(i9, i8, i, i6);
            cjcVar.e(i4, i3, i2, i5);
            ua4 ua4Var3 = ua4Var;
            ua4Var3.c(0.0f);
            ua4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            ua4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            bjcVar.d(f3);
            cjcVar2.d(i9, i8, i7, i6);
            cjcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(e9d e9dVar) {
        int i;
        e9d b = b(e9dVar);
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

    public e9d b(e9d e9dVar) {
        return e9dVar;
    }
}
