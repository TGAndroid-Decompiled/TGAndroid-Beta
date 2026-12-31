package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class p35 extends z25 {
    public q35 H;
    public q35 I;
    public q35 J;
    public g45 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final b45 f;
    public final k35 h;
    public final qyh n;
    public final qyh r;
    public qyh s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public p35(b45 b45Var) {
        k35 k35Var;
        boolean z;
        qyh l35Var;
        q35 q35Var = q35.b;
        this.H = q35Var;
        this.I = q35Var;
        this.J = q35Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = b45Var;
        if (b45Var instanceof k35) {
            k35Var = (k35) b45Var;
        } else {
            k35Var = null;
        }
        this.h = k35Var;
        if (b45Var instanceof i45) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                l35Var = new m35(this);
            } else {
                l35Var = new l35(this, false);
            }
            this.n = l35Var;
            this.r = l35Var;
        } else if (i >= 33) {
            this.n = new o35(this);
            this.r = new m35(this);
        } else if (i >= 31) {
            this.n = new n35(this);
            this.r = new m35(this);
        } else {
            this.n = new l35(this, true);
            this.r = new l35(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p35.draw(android.graphics.Canvas):void");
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
    public final void g(a45 a45Var) {
        qyh qyhVar;
        boolean z = a45Var.a;
        qyh qyhVar2 = this.r;
        if (z) {
            qyhVar = this.n;
        } else {
            qyhVar = qyhVar2;
        }
        qyh qyhVar3 = this.s;
        if (qyhVar3 != qyhVar) {
            if (qyhVar3 != null) {
                qyhVar3.b();
            }
            this.s = qyhVar;
            qyhVar.e(this.c / 255.0f);
            if (this.s == qyhVar2) {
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
        qyh qyhVar = this.s;
        qyhVar.getClass();
        return !(qyhVar instanceof l35);
    }

    public final LinearGradient l(q35 q35Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (q35Var == null) {
            i3 = -1;
        } else {
            i3 = q35Var.a;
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
        f65.a(f65.i, i, iArr);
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
        g45 g45Var = this.K;
        if (g45Var != null) {
            this.L = ave.q1(this.M / 255.0f, g45Var.b);
            this.N = ave.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
