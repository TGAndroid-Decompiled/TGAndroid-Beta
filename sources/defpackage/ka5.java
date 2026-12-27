package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class ka5 extends u95 {
    public la5 H;
    public la5 I;
    public la5 J;
    public bb5 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final wa5 f;
    public final fa5 h;
    public final uvg n;
    public final uvg r;
    public uvg s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public ka5(wa5 wa5Var) {
        fa5 fa5Var;
        boolean z;
        uvg ga5Var;
        la5 la5Var = la5.b;
        this.H = la5Var;
        this.I = la5Var;
        this.J = la5Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = wa5Var;
        if (wa5Var instanceof fa5) {
            fa5Var = (fa5) wa5Var;
        } else {
            fa5Var = null;
        }
        this.h = fa5Var;
        if (wa5Var instanceof db5) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                ga5Var = new ha5(this);
            } else {
                ga5Var = new ga5(this, false);
            }
            this.n = ga5Var;
            this.r = ga5Var;
        } else if (i >= 33) {
            this.n = new ja5(this);
            this.r = new ha5(this);
        } else if (i >= 31) {
            this.n = new ia5(this);
            this.r = new ha5(this);
        } else {
            this.n = new ga5(this, true);
            this.r = new ga5(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka5.draw(android.graphics.Canvas):void");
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
    public final void g(va5 va5Var) {
        uvg uvgVar;
        boolean z = va5Var.a;
        uvg uvgVar2 = this.r;
        if (z) {
            uvgVar = this.n;
        } else {
            uvgVar = uvgVar2;
        }
        uvg uvgVar3 = this.s;
        if (uvgVar3 != uvgVar) {
            if (uvgVar3 != null) {
                uvgVar3.b();
            }
            this.s = uvgVar;
            uvgVar.e(this.c / 255.0f);
            if (this.s == uvgVar2) {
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
        uvg uvgVar = this.s;
        uvgVar.getClass();
        return !(uvgVar instanceof ga5);
    }

    public final LinearGradient l(la5 la5Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (la5Var == null) {
            i3 = -1;
        } else {
            i3 = la5Var.a;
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
        cd5.a(cd5.i, i, iArr);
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
        bb5 bb5Var = this.K;
        if (bb5Var != null) {
            this.L = ord.q1(this.M / 255.0f, bb5Var.b);
            this.N = ord.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
