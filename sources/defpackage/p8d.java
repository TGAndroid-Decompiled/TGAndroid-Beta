package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class p8d implements m8d, l8d, c7d {
    public d7d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final z94 a;
    public final gic b = new gic(0.0f);
    public final hic c = new hic();
    public final hic d = new hic();
    public final on e = new on((int[]) null);
    public final pl4 f;
    public final Runnable h;
    public boolean n;
    public f8d r;
    public byte s;
    public int w;
    public int x;
    public final o8d y;

    public p8d(Runnable runnable) {
        n8d n8dVar = new n8d(this, (byte) 0);
        ?? obj = new Object();
        obj.c = t06.a;
        obj.d = new tb5(obj, (byte) 24);
        obj.b = n8dVar;
        Typeface typeface = gl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new o8d(this, (byte) 0);
        this.h = runnable;
        this.a = new z94(0, new qob(this, runnable, (byte) 5), gb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new o8d(this, (byte) 1));
        }
    }

    @Override
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        on onVar = this.e;
        if (!z2 && z) {
            this.n = true;
            onVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            onVar.e();
        }
    }

    public final float c() {
        d7d d7dVar = this.E;
        hic hicVar = this.d;
        if (d7dVar != null && this.H > 0) {
            return Math.max(this.G, hicVar.d.a);
        }
        return hicVar.d.a;
    }

    public final float d() {
        d7d d7dVar = this.E;
        hic hicVar = this.c;
        if (d7dVar != null && this.H > 0) {
            return Math.max(this.G, hicVar.d.a);
        }
        return hicVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final kt5 f(int i) {
        f8d f8dVar = this.r;
        if (f8dVar != null) {
            return f8dVar.a.f(i);
        }
        return kt5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        gl.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + gl.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            o8d o8dVar = this.y;
            gl.r(o8dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                gl.e3(o8dVar, 1000L);
            }
        }
    }

    public final void j(f8d f8dVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(f8dVar, z);
    }

    public final void k(f8d f8dVar, boolean z) {
        kt5 kt5Var;
        kt5 kt5Var2;
        boolean z2;
        t06 t06Var;
        float f;
        int i;
        z94 z94Var;
        float f2;
        f8d b = b(f8dVar);
        this.r = b;
        if (b != null) {
            c8d c8dVar = b.a;
            kt5Var = kt5.a(c8dVar.f(647), c8dVar.g(647));
            kt5Var2 = c8dVar.f(8);
        } else {
            kt5Var = kt5.e;
            kt5Var2 = kt5Var;
        }
        pl4 pl4Var = this.f;
        t06 t06Var2 = (t06) pl4Var.c;
        if (kt5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                t06Var = t06.d;
            } else {
                t06Var = t06.a;
            }
        } else if (z2) {
            t06Var = t06.c;
        } else {
            t06Var = t06.b;
        }
        if (t06Var2 != t06Var) {
            pl4Var.a(t06Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && kt5Var2.d > 0) {
            this.w = 0;
        }
        kt5 a = kt5.a(kt5Var2, kt5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        kt5 a2 = kt5.a(kt5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        z94 z94Var2 = this.a;
        hic hicVar = this.d;
        hic hicVar2 = this.c;
        gic gicVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!gicVar.b(f)) {
                z94Var = z94Var2;
                i = i7;
                if (!hicVar2.b(i9, i8, i7, i6) && !hicVar.b(i4, i3, i2, i5)) {
                    if (t06Var2 != t06Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                z94Var = z94Var2;
            }
            z94Var.b();
            gicVar.c(false);
            hicVar2.c(false);
            hicVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            gicVar.c = f2;
            hicVar2.e(i9, i8, i, i6);
            hicVar.e(i4, i3, i2, i5);
            z94 z94Var3 = z94Var;
            z94Var3.c(0.0f);
            z94Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            z94Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            gicVar.d(f3);
            hicVar2.d(i9, i8, i7, i6);
            hicVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void o(f8d f8dVar) {
        int i;
        f8d b = b(f8dVar);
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

    public f8d b(f8d f8dVar) {
        return f8dVar;
    }
}
