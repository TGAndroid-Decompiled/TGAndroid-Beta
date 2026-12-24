package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class qa5 extends aa5 {
    public ra5 H;
    public ra5 I;
    public ra5 J;
    public hb5 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final cb5 f;
    public final la5 h;
    public final ncf n;
    public final ncf r;
    public ncf s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public qa5(cb5 cb5Var) {
        la5 la5Var;
        boolean z;
        ncf ma5Var;
        ra5 ra5Var = ra5.b;
        this.H = ra5Var;
        this.I = ra5Var;
        this.J = ra5Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = cb5Var;
        if (cb5Var instanceof la5) {
            la5Var = (la5) cb5Var;
        } else {
            la5Var = null;
        }
        this.h = la5Var;
        if (cb5Var instanceof jb5) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                ma5Var = new na5(this);
            } else {
                ma5Var = new ma5(this, false);
            }
            this.n = ma5Var;
            this.r = ma5Var;
        } else if (i >= 33) {
            this.n = new pa5(this);
            this.r = new na5(this);
        } else if (i >= 31) {
            this.n = new oa5(this);
            this.r = new na5(this);
        } else {
            this.n = new ma5(this, true);
            this.r = new ma5(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa5.draw(android.graphics.Canvas):void");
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
    public final void g(bb5 bb5Var) {
        ncf ncfVar;
        boolean z = bb5Var.a;
        ncf ncfVar2 = this.r;
        if (z) {
            ncfVar = this.n;
        } else {
            ncfVar = ncfVar2;
        }
        ncf ncfVar3 = this.s;
        if (ncfVar3 != ncfVar) {
            if (ncfVar3 != null) {
                ncfVar3.b();
            }
            this.s = ncfVar;
            ncfVar.e(this.c / 255.0f);
            if (this.s == ncfVar2) {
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
        ncf ncfVar = this.s;
        ncfVar.getClass();
        return !(ncfVar instanceof ma5);
    }

    public final LinearGradient l(ra5 ra5Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (ra5Var == null) {
            i3 = -1;
        } else {
            i3 = ra5Var.a;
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
        id5.a(id5.i, i, iArr);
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
        hb5 hb5Var = this.K;
        if (hb5Var != null) {
            this.L = l8c.q1(this.M / 255.0f, hb5Var.b);
            this.N = l8c.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
