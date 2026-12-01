package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class l8d implements i8d, h8d, y6d {
    public z6d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final z94 a;
    public final aic b = new aic(0.0f);
    public final bic c = new bic();
    public final bic d = new bic();
    public final on e = new on((int[]) null);
    public final pl4 f;
    public final Runnable h;
    public boolean n;
    public b8d r;
    public byte s;
    public int w;
    public int x;
    public final k8d y;

    public l8d(Runnable runnable) {
        j8d j8dVar = new j8d(this, (byte) 0);
        ?? obj = new Object();
        obj.c = t06.a;
        obj.d = new tb5(obj, (byte) 24);
        obj.b = j8dVar;
        Typeface typeface = gl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new k8d(this, (byte) 0);
        this.h = runnable;
        this.a = new z94(0, new mob(this, runnable, (byte) 5), gb.w, 250L);
    }

    @Override
    public final void P() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new k8d(this, (byte) 1));
        }
    }

    @Override
    public final View R() {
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
        z6d z6dVar = this.E;
        bic bicVar = this.d;
        if (z6dVar != null && this.H > 0) {
            return Math.max(this.G, bicVar.d.a);
        }
        return bicVar.d.a;
    }

    public final float d() {
        z6d z6dVar = this.E;
        bic bicVar = this.c;
        if (z6dVar != null && this.H > 0) {
            return Math.max(this.G, bicVar.d.a);
        }
        return bicVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final kt5 f(int i) {
        b8d b8dVar = this.r;
        if (b8dVar != null) {
            return b8dVar.a.f(i);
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
            k8d k8dVar = this.y;
            gl.r(k8dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                gl.e3(k8dVar, 1000L);
            }
        }
    }

    public final void j(b8d b8dVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(b8dVar, z);
    }

    public final void k(b8d b8dVar, boolean z) {
        kt5 kt5Var;
        kt5 kt5Var2;
        boolean z2;
        t06 t06Var;
        float f;
        int i;
        z94 z94Var;
        float f2;
        b8d b = b(b8dVar);
        this.r = b;
        if (b != null) {
            y7d y7dVar = b.a;
            kt5Var = kt5.a(y7dVar.f(647), y7dVar.g(647));
            kt5Var2 = y7dVar.f(8);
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
        bic bicVar = this.d;
        bic bicVar2 = this.c;
        aic aicVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!aicVar.b(f)) {
                z94Var = z94Var2;
                i = i7;
                if (!bicVar2.b(i9, i8, i7, i6) && !bicVar.b(i4, i3, i2, i5)) {
                    if (t06Var2 != t06Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                z94Var = z94Var2;
            }
            z94Var.b();
            aicVar.c(false);
            bicVar2.c(false);
            bicVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            aicVar.c = f2;
            bicVar2.e(i9, i8, i, i6);
            bicVar.e(i4, i3, i2, i5);
            z94 z94Var3 = z94Var;
            z94Var3.c(0.0f);
            z94Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            z94Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            aicVar.d(f3);
            bicVar2.d(i9, i8, i7, i6);
            bicVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void o(b8d b8dVar) {
        int i;
        b8d b = b(b8dVar);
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

    public b8d b(b8d b8dVar) {
        return b8dVar;
    }
}
