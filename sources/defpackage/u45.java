package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class u45 extends e45 {
    public v45 E;
    public v45 F;
    public v45 G;
    public l55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final g55 f;
    public final p45 h;
    public final kze n;
    public final kze r;
    public kze s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public u45(g55 g55Var) {
        p45 p45Var;
        boolean z;
        kze q45Var;
        v45 v45Var = v45.b;
        this.E = v45Var;
        this.F = v45Var;
        this.G = v45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = g55Var;
        if (g55Var instanceof p45) {
            p45Var = (p45) g55Var;
        } else {
            p45Var = null;
        }
        this.h = p45Var;
        if (g55Var instanceof n55) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                q45Var = new r45(this);
            } else {
                q45Var = new q45(this, false);
            }
            this.n = q45Var;
            this.r = q45Var;
        } else if (i >= 33) {
            this.n = new t45(this);
            this.r = new r45(this);
        } else if (i >= 31) {
            this.n = new s45(this);
            this.r = new r45(this);
        } else {
            this.n = new q45(this, true);
            this.r = new q45(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u45.draw(android.graphics.Canvas):void");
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
    public final void g(f55 f55Var) {
        kze kzeVar;
        boolean z = f55Var.a;
        kze kzeVar2 = this.r;
        if (z) {
            kzeVar = this.n;
        } else {
            kzeVar = kzeVar2;
        }
        kze kzeVar3 = this.s;
        if (kzeVar3 != kzeVar) {
            if (kzeVar3 != null) {
                kzeVar3.b();
            }
            this.s = kzeVar;
            kzeVar.e(this.c / 255.0f);
            if (this.s == kzeVar2) {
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
        kze kzeVar = this.s;
        kzeVar.getClass();
        return !(kzeVar instanceof q45);
    }

    public final LinearGradient l(v45 v45Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (v45Var == null) {
            i3 = -1;
        } else {
            i3 = v45Var.a;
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
        l75.a(l75.i, i, iArr);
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
        l55 l55Var = this.H;
        if (l55Var != null) {
            this.I = gyb.p1(this.J / 255.0f, l55Var.b);
            this.K = gyb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
