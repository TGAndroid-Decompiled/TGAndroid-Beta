package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class k25 extends t15 {
    public l25 E;
    public l25 F;
    public l25 G;
    public y25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final w25 f;
    public final f25 h;
    public final pue n;
    public final pue r;
    public pue s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public k25(w25 w25Var) {
        f25 f25Var;
        boolean z;
        pue g25Var;
        l25 l25Var = l25.b;
        this.E = l25Var;
        this.F = l25Var;
        this.G = l25Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = w25Var;
        if (w25Var instanceof f25) {
            f25Var = (f25) w25Var;
        } else {
            f25Var = null;
        }
        this.h = f25Var;
        if (w25Var instanceof a35) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                g25Var = new h25(this);
            } else {
                g25Var = new g25(this, false);
            }
            this.n = g25Var;
            this.r = g25Var;
        } else if (i >= 33) {
            this.n = new j25(this);
            this.r = new h25(this);
        } else if (i >= 31) {
            this.n = new i25(this);
            this.r = new h25(this);
        } else {
            this.n = new g25(this, true);
            this.r = new g25(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        float f2;
        float f3;
        return (((float) Math.floor((f - f2) / f3)) * i2) + i;
    }

    @Override
    public final void a() {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            this.s.b();
            return;
        }
        RectF rectF = this.M;
        rectF.set(bounds);
        rectF.offset(this.d, this.e);
        this.s.a(bounds, rectF);
    }

    @Override
    public final void draw(android.graphics.Canvas r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k25.draw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean e() {
        return this.s.d();
    }

    @Override
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override
    public final void g(v25 v25Var) {
        pue pueVar;
        boolean z = v25Var.a;
        pue pueVar2 = this.r;
        if (z) {
            pueVar = this.n;
        } else {
            pueVar = pueVar2;
        }
        pue pueVar3 = this.s;
        if (pueVar3 != pueVar) {
            if (pueVar3 != null) {
                pueVar3.b();
            }
            this.s = pueVar;
            pueVar.e(this.c / 255.0f);
            if (this.s == pueVar2) {
                this.x = true;
            } else {
                this.w = true;
            }
            invalidateSelf();
        }
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final boolean j() {
        pue pueVar = this.s;
        pueVar.getClass();
        return !(pueVar instanceof g25);
    }

    public final LinearGradient l(l25 l25Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (l25Var == null) {
            i3 = -1;
        } else {
            i3 = l25Var.a;
        }
        float f3 = 0.0f;
        float f4 = f - 0.0f;
        float max = Math.max(0.0f, f4 - f2);
        if (i3 != -1) {
            max = Math.min(i3, max);
        }
        float f5 = 1.0f;
        float f6 = 1.0f / i2;
        int i4 = this.y;
        if (i4 != 1 && i4 != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            f3 = -0.0f;
        } else {
            f4 = 0.0f;
        }
        float f7 = (f4 + f3) * f6;
        if (z) {
            f5 = -1.0f;
        }
        float max2 = (Math.max(max * f6, 0.001f) * f5) + f7;
        int[] iArr = new int[8];
        x45.a(x45.i, i, iArr);
        int i5 = this.y;
        if (i5 != 1 && i5 != 4) {
            return new LinearGradient(max2, 0.0f, f7, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
        }
        return new LinearGradient(0.0f, max2, 0.0f, f7, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override
    public final void updateColors() {
        y25 y25Var = this.H;
        if (y25Var != null) {
            this.I = xtb.p1(this.J / 255.0f, y25Var.b);
            this.K = xtb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
