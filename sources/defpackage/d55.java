package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class d55 extends n45 {
    public e55 E;
    public e55 F;
    public e55 G;
    public u55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final p55 f;
    public final y45 h;
    public final j2f n;
    public final j2f r;
    public j2f s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public d55(p55 p55Var) {
        y45 y45Var;
        boolean z;
        j2f z45Var;
        e55 e55Var = e55.b;
        this.E = e55Var;
        this.F = e55Var;
        this.G = e55Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = p55Var;
        if (p55Var instanceof y45) {
            y45Var = (y45) p55Var;
        } else {
            y45Var = null;
        }
        this.h = y45Var;
        if (p55Var instanceof w55) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                z45Var = new a55(this);
            } else {
                z45Var = new z45(this, false);
            }
            this.n = z45Var;
            this.r = z45Var;
        } else if (i >= 33) {
            this.n = new c55(this);
            this.r = new a55(this);
        } else if (i >= 31) {
            this.n = new b55(this);
            this.r = new a55(this);
        } else {
            this.n = new z45(this, true);
            this.r = new z45(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d55.draw(android.graphics.Canvas):void");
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
    public final void g(o55 o55Var) {
        j2f j2fVar;
        boolean z = o55Var.a;
        j2f j2fVar2 = this.r;
        if (z) {
            j2fVar = this.n;
        } else {
            j2fVar = j2fVar2;
        }
        j2f j2fVar3 = this.s;
        if (j2fVar3 != j2fVar) {
            if (j2fVar3 != null) {
                j2fVar3.b();
            }
            this.s = j2fVar;
            j2fVar.e(this.c / 255.0f);
            if (this.s == j2fVar2) {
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
        j2f j2fVar = this.s;
        j2fVar.getClass();
        return !(j2fVar instanceof z45);
    }

    public final LinearGradient l(e55 e55Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (e55Var == null) {
            i3 = -1;
        } else {
            i3 = e55Var.a;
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
        t75.a(t75.i, i, iArr);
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
        u55 u55Var = this.H;
        if (u55Var != null) {
            this.I = p0c.p1(this.J / 255.0f, u55Var.b);
            this.K = p0c.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
