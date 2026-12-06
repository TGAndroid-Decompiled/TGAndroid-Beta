package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class ibd implements gbd, fbd, w9d {
    public x9d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final xa4 a;
    public final xkc b = new xkc(0.0f);
    public final ykc c = new ykc();
    public final ykc d = new ykc();
    public final io e = new io((int[]) null);
    public final vm4 f;
    public final Runnable h;
    public boolean n;
    public zad r;
    public byte s;
    public int w;
    public int x;
    public final hbd y;

    public ibd(Runnable runnable) {
        ax9 ax9Var = new ax9(this, (byte) 29);
        ?? obj = new Object();
        obj.c = d26.a;
        obj.d = new dd5(obj, (byte) 24);
        obj.b = ax9Var;
        Typeface typeface = ul.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new hbd(this, (byte) 0);
        this.h = runnable;
        this.a = new xa4(0, new bec(this, runnable, (byte) 6), jb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new hbd(this, (byte) 1));
        }
    }

    @Override
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        io ioVar = this.e;
        if (!z2 && z) {
            this.n = true;
            ioVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            ioVar.e();
        }
    }

    public final float c() {
        x9d x9dVar = this.E;
        ykc ykcVar = this.d;
        if (x9dVar != null && this.H > 0) {
            return Math.max(this.G, ykcVar.d.a);
        }
        return ykcVar.d.a;
    }

    public final float d() {
        x9d x9dVar = this.E;
        ykc ykcVar = this.c;
        if (x9dVar != null && this.H > 0) {
            return Math.max(this.G, ykcVar.d.a);
        }
        return ykcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final uu5 f(int i) {
        zad zadVar = this.r;
        if (zadVar != null) {
            return zadVar.a.f(i);
        }
        return uu5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        ul.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + ul.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            hbd hbdVar = this.y;
            ul.r(hbdVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                ul.f3(hbdVar, 1000L);
            }
        }
    }

    public final void j(zad zadVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(zadVar, z);
    }

    public final void k(zad zadVar, boolean z) {
        uu5 uu5Var;
        uu5 uu5Var2;
        boolean z2;
        d26 d26Var;
        float f;
        int i;
        xa4 xa4Var;
        float f2;
        zad b = b(zadVar);
        this.r = b;
        if (b != null) {
            wad wadVar = b.a;
            uu5Var = uu5.a(wadVar.f(647), wadVar.g(647));
            uu5Var2 = wadVar.f(8);
        } else {
            uu5Var = uu5.e;
            uu5Var2 = uu5Var;
        }
        vm4 vm4Var = this.f;
        d26 d26Var2 = (d26) vm4Var.c;
        if (uu5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                d26Var = d26.d;
            } else {
                d26Var = d26.a;
            }
        } else if (z2) {
            d26Var = d26.c;
        } else {
            d26Var = d26.b;
        }
        if (d26Var2 != d26Var) {
            vm4Var.a(d26Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && uu5Var2.d > 0) {
            this.w = 0;
        }
        uu5 a = uu5.a(uu5Var2, uu5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        uu5 a2 = uu5.a(uu5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        xa4 xa4Var2 = this.a;
        ykc ykcVar = this.d;
        ykc ykcVar2 = this.c;
        xkc xkcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!xkcVar.b(f)) {
                xa4Var = xa4Var2;
                i = i7;
                if (!ykcVar2.b(i9, i8, i7, i6) && !ykcVar.b(i4, i3, i2, i5)) {
                    if (d26Var2 != d26Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                xa4Var = xa4Var2;
            }
            xa4Var.b();
            xkcVar.c(false);
            ykcVar2.c(false);
            ykcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            xkcVar.c = f2;
            ykcVar2.e(i9, i8, i, i6);
            ykcVar.e(i4, i3, i2, i5);
            xa4 xa4Var3 = xa4Var;
            xa4Var3.c(0.0f);
            xa4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            xa4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            xkcVar.d(f3);
            ykcVar2.d(i9, i8, i7, i6);
            ykcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(zad zadVar) {
        int i;
        zad b = b(zadVar);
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

    public zad b(zad zadVar) {
        return zadVar;
    }
}
