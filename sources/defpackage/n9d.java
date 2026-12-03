package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class n9d implements k9d, j9d, a8d {
    public b8d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ta4 a;
    public final ajc b = new ajc(0.0f);
    public final bjc c = new bjc();
    public final bjc d = new bjc();
    public final bo e = new bo((int[]) null);
    public final jm4 f;
    public final Runnable h;
    public boolean n;
    public d9d r;
    public byte s;
    public int w;
    public int x;
    public final m9d y;

    public n9d(Runnable runnable) {
        l9d l9dVar = new l9d(this, (byte) 0);
        ?? obj = new Object();
        obj.c = n16.a;
        obj.d = new qc5(obj, (byte) 23);
        obj.b = l9dVar;
        Typeface typeface = ol.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new m9d(this, (byte) 0);
        this.h = runnable;
        this.a = new ta4(0, new pib(this, runnable, (byte) 8), hb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new m9d(this, (byte) 1));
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
        b8d b8dVar = this.E;
        bjc bjcVar = this.d;
        if (b8dVar != null && this.H > 0) {
            return Math.max(this.G, bjcVar.d.a);
        }
        return bjcVar.d.a;
    }

    public final float d() {
        b8d b8dVar = this.E;
        bjc bjcVar = this.c;
        if (b8dVar != null && this.H > 0) {
            return Math.max(this.G, bjcVar.d.a);
        }
        return bjcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final eu5 f(int i) {
        d9d d9dVar = this.r;
        if (d9dVar != null) {
            return d9dVar.a.f(i);
        }
        return eu5.e;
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
            m9d m9dVar = this.y;
            ol.r(m9dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                ol.e3(m9dVar, 1000L);
            }
        }
    }

    public final void j(d9d d9dVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(d9dVar, z);
    }

    public final void k(d9d d9dVar, boolean z) {
        eu5 eu5Var;
        eu5 eu5Var2;
        boolean z2;
        n16 n16Var;
        float f;
        int i;
        ta4 ta4Var;
        float f2;
        d9d b = b(d9dVar);
        this.r = b;
        if (b != null) {
            a9d a9dVar = b.a;
            eu5Var = eu5.a(a9dVar.f(647), a9dVar.g(647));
            eu5Var2 = a9dVar.f(8);
        } else {
            eu5Var = eu5.e;
            eu5Var2 = eu5Var;
        }
        jm4 jm4Var = this.f;
        n16 n16Var2 = (n16) jm4Var.c;
        if (eu5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                n16Var = n16.d;
            } else {
                n16Var = n16.a;
            }
        } else if (z2) {
            n16Var = n16.c;
        } else {
            n16Var = n16.b;
        }
        if (n16Var2 != n16Var) {
            jm4Var.a(n16Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && eu5Var2.d > 0) {
            this.w = 0;
        }
        eu5 a = eu5.a(eu5Var2, eu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        eu5 a2 = eu5.a(eu5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ta4 ta4Var2 = this.a;
        bjc bjcVar = this.d;
        bjc bjcVar2 = this.c;
        ajc ajcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!ajcVar.b(f)) {
                ta4Var = ta4Var2;
                i = i7;
                if (!bjcVar2.b(i9, i8, i7, i6) && !bjcVar.b(i4, i3, i2, i5)) {
                    if (n16Var2 != n16Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                ta4Var = ta4Var2;
            }
            ta4Var.b();
            ajcVar.c(false);
            bjcVar2.c(false);
            bjcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ajcVar.c = f2;
            bjcVar2.e(i9, i8, i, i6);
            bjcVar.e(i4, i3, i2, i5);
            ta4 ta4Var3 = ta4Var;
            ta4Var3.c(0.0f);
            ta4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            ta4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            ajcVar.d(f3);
            bjcVar2.d(i9, i8, i7, i6);
            bjcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(d9d d9dVar) {
        int i;
        d9d b = b(d9dVar);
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

    public d9d b(d9d d9dVar) {
        return d9dVar;
    }
}
