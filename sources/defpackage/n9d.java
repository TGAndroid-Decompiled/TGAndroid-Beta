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
    public final ua4 a;
    public final bjc b = new bjc(0.0f);
    public final cjc c = new cjc();
    public final cjc d = new cjc();
    public final co e = new co((int[]) null);
    public final km4 f;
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
        obj.c = p16.a;
        obj.d = new sc5(obj, (byte) 23);
        obj.b = l9dVar;
        Typeface typeface = pl.a;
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
        this.a = new ua4(0, new qib(this, runnable, (byte) 8), hb.w, 250L);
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
        b8d b8dVar = this.E;
        cjc cjcVar = this.d;
        if (b8dVar != null && this.H > 0) {
            return Math.max(this.G, cjcVar.d.a);
        }
        return cjcVar.d.a;
    }

    public final float d() {
        b8d b8dVar = this.E;
        cjc cjcVar = this.c;
        if (b8dVar != null && this.H > 0) {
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

    public final gu5 f(int i) {
        d9d d9dVar = this.r;
        if (d9dVar != null) {
            return d9dVar.a.f(i);
        }
        return gu5.e;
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
            m9d m9dVar = this.y;
            pl.r(m9dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                pl.f3(m9dVar, 1000L);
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
        gu5 gu5Var;
        gu5 gu5Var2;
        boolean z2;
        p16 p16Var;
        float f;
        int i;
        ua4 ua4Var;
        float f2;
        d9d b = b(d9dVar);
        this.r = b;
        if (b != null) {
            a9d a9dVar = b.a;
            gu5Var = gu5.a(a9dVar.f(647), a9dVar.g(647));
            gu5Var2 = a9dVar.f(8);
        } else {
            gu5Var = gu5.e;
            gu5Var2 = gu5Var;
        }
        km4 km4Var = this.f;
        p16 p16Var2 = (p16) km4Var.c;
        if (gu5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                p16Var = p16.d;
            } else {
                p16Var = p16.a;
            }
        } else if (z2) {
            p16Var = p16.c;
        } else {
            p16Var = p16.b;
        }
        if (p16Var2 != p16Var) {
            km4Var.a(p16Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && gu5Var2.d > 0) {
            this.w = 0;
        }
        gu5 a = gu5.a(gu5Var2, gu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        gu5 a2 = gu5.a(gu5Var, a);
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
                    if (p16Var2 != p16Var) {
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
