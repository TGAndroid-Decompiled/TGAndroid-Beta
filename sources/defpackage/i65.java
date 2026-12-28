package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class i65 extends s55 {
    public j65 H;
    public j65 I;
    public j65 J;
    public z65 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final u65 f;
    public final d65 h;
    public final tmh n;
    public final tmh r;
    public tmh s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public i65(u65 u65Var) {
        d65 d65Var;
        boolean z;
        tmh e65Var;
        j65 j65Var = j65.b;
        this.H = j65Var;
        this.I = j65Var;
        this.J = j65Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = u65Var;
        if (u65Var instanceof d65) {
            d65Var = (d65) u65Var;
        } else {
            d65Var = null;
        }
        this.h = d65Var;
        if (u65Var instanceof b75) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                e65Var = new f65(this);
            } else {
                e65Var = new e65(this, false);
            }
            this.n = e65Var;
            this.r = e65Var;
        } else if (i >= 33) {
            this.n = new h65(this);
            this.r = new f65(this);
        } else if (i >= 31) {
            this.n = new g65(this);
            this.r = new f65(this);
        } else {
            this.n = new e65(this, true);
            this.r = new e65(this, false);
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
        RectF rectF = this.P;
        rectF.set(bounds);
        rectF.offset(this.d, this.e);
        this.s.a(bounds, rectF);
    }

    @Override
    public final void draw(android.graphics.Canvas r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i65.draw(android.graphics.Canvas):void");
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
    public final void g(t65 t65Var) {
        tmh tmhVar;
        boolean z = t65Var.a;
        tmh tmhVar2 = this.r;
        if (z) {
            tmhVar = this.n;
        } else {
            tmhVar = tmhVar2;
        }
        tmh tmhVar3 = this.s;
        if (tmhVar3 != tmhVar) {
            if (tmhVar3 != null) {
                tmhVar3.b();
            }
            this.s = tmhVar;
            tmhVar.e(this.c / 255.0f);
            if (this.s == tmhVar2) {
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
        tmh tmhVar = this.s;
        tmhVar.getClass();
        return !(tmhVar instanceof e65);
    }

    public final LinearGradient l(j65 j65Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (j65Var == null) {
            i3 = -1;
        } else {
            i3 = j65Var.a;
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
        z85.a(z85.i, i, iArr);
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
        z65 z65Var = this.K;
        if (z65Var != null) {
            this.L = aje.q1(this.M / 255.0f, z65Var.b);
            this.N = aje.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
