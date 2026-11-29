package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class u05 extends d05 {
    public v05 E;
    public v05 F;
    public v05 G;
    public h15 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final f15 f;
    public final p05 h;
    public final bre n;
    public final bre r;
    public bre s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public u05(f15 f15Var) {
        p05 p05Var;
        boolean z;
        bre q05Var;
        v05 v05Var = v05.b;
        this.E = v05Var;
        this.F = v05Var;
        this.G = v05Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = f15Var;
        if (f15Var instanceof p05) {
            p05Var = (p05) f15Var;
        } else {
            p05Var = null;
        }
        this.h = p05Var;
        if (f15Var instanceof j15) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                q05Var = new r05(this);
            } else {
                q05Var = new q05(this, false);
            }
            this.n = q05Var;
            this.r = q05Var;
        } else if (i >= 33) {
            this.n = new t05(this);
            this.r = new r05(this);
        } else if (i >= 31) {
            this.n = new s05(this);
            this.r = new r05(this);
        } else {
            this.n = new q05(this, true);
            this.r = new q05(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u05.draw(android.graphics.Canvas):void");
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
    public final void g(e15 e15Var) {
        bre breVar;
        boolean z = e15Var.a;
        bre breVar2 = this.r;
        if (z) {
            breVar = this.n;
        } else {
            breVar = breVar2;
        }
        bre breVar3 = this.s;
        if (breVar3 != breVar) {
            if (breVar3 != null) {
                breVar3.b();
            }
            this.s = breVar;
            breVar.e(this.c / 255.0f);
            if (this.s == breVar2) {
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
        bre breVar = this.s;
        breVar.getClass();
        return !(breVar instanceof q05);
    }

    public final LinearGradient l(v05 v05Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (v05Var == null) {
            i3 = -1;
        } else {
            i3 = v05Var.a;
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
        f35.a(f35.i, i, iArr);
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
        h15 h15Var = this.H;
        if (h15Var != null) {
            this.I = brb.p1(this.J / 255.0f, h15Var.b);
            this.K = brb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
