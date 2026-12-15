package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class p45 extends z35 {
    public q45 E;
    public q45 F;
    public q45 G;
    public g55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final b55 f;
    public final k45 h;
    public final wye n;
    public final wye r;
    public wye s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public p45(b55 b55Var) {
        k45 k45Var;
        boolean z;
        wye l45Var;
        q45 q45Var = q45.b;
        this.E = q45Var;
        this.F = q45Var;
        this.G = q45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = b55Var;
        if (b55Var instanceof k45) {
            k45Var = (k45) b55Var;
        } else {
            k45Var = null;
        }
        this.h = k45Var;
        if (b55Var instanceof i55) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                l45Var = new m45(this);
            } else {
                l45Var = new l45(this, false);
            }
            this.n = l45Var;
            this.r = l45Var;
        } else if (i >= 33) {
            this.n = new o45(this);
            this.r = new m45(this);
        } else if (i >= 31) {
            this.n = new n45(this);
            this.r = new m45(this);
        } else {
            this.n = new l45(this, true);
            this.r = new l45(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p45.draw(android.graphics.Canvas):void");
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
    public final void g(a55 a55Var) {
        wye wyeVar;
        boolean z = a55Var.a;
        wye wyeVar2 = this.r;
        if (z) {
            wyeVar = this.n;
        } else {
            wyeVar = wyeVar2;
        }
        wye wyeVar3 = this.s;
        if (wyeVar3 != wyeVar) {
            if (wyeVar3 != null) {
                wyeVar3.b();
            }
            this.s = wyeVar;
            wyeVar.e(this.c / 255.0f);
            if (this.s == wyeVar2) {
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
        wye wyeVar = this.s;
        wyeVar.getClass();
        return !(wyeVar instanceof l45);
    }

    public final LinearGradient l(q45 q45Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (q45Var == null) {
            i3 = -1;
        } else {
            i3 = q45Var.a;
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
        g75.a(g75.i, i, iArr);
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
        g55 g55Var = this.H;
        if (g55Var != null) {
            this.I = vxb.p1(this.J / 255.0f, g55Var.b);
            this.K = vxb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
