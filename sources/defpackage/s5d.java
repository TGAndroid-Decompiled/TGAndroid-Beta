package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class s5d implements p5d, o5d, f4d {
    public g4d E;
    public View F;
    public int G;
    public int H;
    public final c94 a;
    public final rfc b = new rfc(0.0f);
    public final sfc c = new sfc();
    public final sfc d = new sfc();
    public final on e = new on(null);
    public final nk4 f;
    public final Runnable h;
    public boolean n;
    public i5d r;
    public byte s;
    public int w;
    public int x;
    public final r5d y;

    public s5d(Runnable runnable) {
        q5d q5dVar = new q5d(this, (byte) 0);
        ?? obj = new Object();
        obj.c = ty5.a;
        obj.d = new ib5(obj, (byte) 19);
        obj.b = q5dVar;
        Typeface typeface = gl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new r5d(this, (byte) 0);
        this.h = runnable;
        this.a = new c94(0, new qkc(this, runnable, (byte) 3), gb.w, 250L);
    }

    @Override
    public final void O() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new r5d(this, (byte) 1));
        }
    }

    @Override
    public final View Q() {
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
        g4d g4dVar = this.E;
        sfc sfcVar = this.d;
        if (g4dVar != null && this.H > 0) {
            return Math.max(this.G, sfcVar.d.a);
        }
        return sfcVar.d.a;
    }

    public final float d() {
        g4d g4dVar = this.E;
        sfc sfcVar = this.c;
        if (g4dVar != null && this.H > 0) {
            return Math.max(this.G, sfcVar.d.a);
        }
        return sfcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final lr5 f(int i) {
        i5d i5dVar = this.r;
        if (i5dVar != null) {
            return i5dVar.a.f(i);
        }
        return lr5.e;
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
            r5d r5dVar = this.y;
            gl.r(r5dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                gl.e3(r5dVar, 1000L);
            }
        }
    }

    public final void j(i5d i5dVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(i5dVar, z);
    }

    public final void k(i5d i5dVar, boolean z) {
        lr5 lr5Var;
        lr5 lr5Var2;
        boolean z2;
        ty5 ty5Var;
        float f;
        int i;
        c94 c94Var;
        float f2;
        i5d b = b(i5dVar);
        this.r = b;
        if (b != null) {
            f5d f5dVar = b.a;
            lr5Var = lr5.a(f5dVar.f(647), f5dVar.g(647));
            lr5Var2 = f5dVar.f(8);
        } else {
            lr5Var = lr5.e;
            lr5Var2 = lr5Var;
        }
        nk4 nk4Var = this.f;
        ty5 ty5Var2 = (ty5) nk4Var.c;
        if (lr5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                ty5Var = ty5.d;
            } else {
                ty5Var = ty5.a;
            }
        } else if (z2) {
            ty5Var = ty5.c;
        } else {
            ty5Var = ty5.b;
        }
        if (ty5Var2 != ty5Var) {
            nk4Var.a(ty5Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && lr5Var2.d > 0) {
            this.w = 0;
        }
        lr5 a = lr5.a(lr5Var2, lr5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        lr5 a2 = lr5.a(lr5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        c94 c94Var2 = this.a;
        sfc sfcVar = this.d;
        sfc sfcVar2 = this.c;
        rfc rfcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!rfcVar.b(f)) {
                c94Var = c94Var2;
                i = i7;
                if (!sfcVar2.b(i9, i8, i7, i6) && !sfcVar.b(i4, i3, i2, i5)) {
                    if (ty5Var2 != ty5Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                c94Var = c94Var2;
            }
            c94Var.b();
            rfcVar.c(false);
            sfcVar2.c(false);
            sfcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            rfcVar.c = f2;
            sfcVar2.e(i9, i8, i, i6);
            sfcVar.e(i4, i3, i2, i5);
            c94 c94Var3 = c94Var;
            c94Var3.c(0.0f);
            c94Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            c94Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            rfcVar.d(f3);
            sfcVar2.d(i9, i8, i7, i6);
            sfcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void o(i5d i5dVar) {
        int i;
        i5d b = b(i5dVar);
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

    public i5d b(i5d i5dVar) {
        return i5dVar;
    }
}
