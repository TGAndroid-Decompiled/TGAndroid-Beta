package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class p15 extends y05 {
    public q15 E;
    public q15 F;
    public q15 G;
    public d25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final b25 f;
    public final k15 h;
    public final mte n;
    public final mte r;
    public mte s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public p15(b25 b25Var) {
        k15 k15Var;
        boolean z;
        mte l15Var;
        q15 q15Var = q15.b;
        this.E = q15Var;
        this.F = q15Var;
        this.G = q15Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = b25Var;
        if (b25Var instanceof k15) {
            k15Var = (k15) b25Var;
        } else {
            k15Var = null;
        }
        this.h = k15Var;
        if (b25Var instanceof f25) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                l15Var = new m15(this);
            } else {
                l15Var = new l15(this, false);
            }
            this.n = l15Var;
            this.r = l15Var;
        } else if (i >= 33) {
            this.n = new o15(this);
            this.r = new m15(this);
        } else if (i >= 31) {
            this.n = new n15(this);
            this.r = new m15(this);
        } else {
            this.n = new l15(this, true);
            this.r = new l15(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p15.draw(android.graphics.Canvas):void");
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
    public final void g(a25 a25Var) {
        mte mteVar;
        boolean z = a25Var.a;
        mte mteVar2 = this.r;
        if (z) {
            mteVar = this.n;
        } else {
            mteVar = mteVar2;
        }
        mte mteVar3 = this.s;
        if (mteVar3 != mteVar) {
            if (mteVar3 != null) {
                mteVar3.b();
            }
            this.s = mteVar;
            mteVar.e(this.c / 255.0f);
            if (this.s == mteVar2) {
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
        mte mteVar = this.s;
        mteVar.getClass();
        return !(mteVar instanceof l15);
    }

    public final LinearGradient l(q15 q15Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (q15Var == null) {
            i3 = -1;
        } else {
            i3 = q15Var.a;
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
        c45.a(c45.i, i, iArr);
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
        d25 d25Var = this.H;
        if (d25Var != null) {
            this.I = zsb.p1(this.J / 255.0f, d25Var.b);
            this.K = zsb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
