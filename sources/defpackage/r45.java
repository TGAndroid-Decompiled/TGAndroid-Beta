package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class r45 extends b45 {
    public s45 E;
    public s45 F;
    public s45 G;
    public i55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final d55 f;
    public final m45 h;
    public final gze n;
    public final gze r;
    public gze s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public r45(d55 d55Var) {
        m45 m45Var;
        boolean z;
        gze n45Var;
        s45 s45Var = s45.b;
        this.E = s45Var;
        this.F = s45Var;
        this.G = s45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = d55Var;
        if (d55Var instanceof m45) {
            m45Var = (m45) d55Var;
        } else {
            m45Var = null;
        }
        this.h = m45Var;
        if (d55Var instanceof k55) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                n45Var = new o45(this);
            } else {
                n45Var = new n45(this, false);
            }
            this.n = n45Var;
            this.r = n45Var;
        } else if (i >= 33) {
            this.n = new q45(this);
            this.r = new o45(this);
        } else if (i >= 31) {
            this.n = new p45(this);
            this.r = new o45(this);
        } else {
            this.n = new n45(this, true);
            this.r = new n45(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r45.draw(android.graphics.Canvas):void");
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
    public final void g(c55 c55Var) {
        gze gzeVar;
        boolean z = c55Var.a;
        gze gzeVar2 = this.r;
        if (z) {
            gzeVar = this.n;
        } else {
            gzeVar = gzeVar2;
        }
        gze gzeVar3 = this.s;
        if (gzeVar3 != gzeVar) {
            if (gzeVar3 != null) {
                gzeVar3.b();
            }
            this.s = gzeVar;
            gzeVar.e(this.c / 255.0f);
            if (this.s == gzeVar2) {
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
        gze gzeVar = this.s;
        gzeVar.getClass();
        return !(gzeVar instanceof n45);
    }

    public final LinearGradient l(s45 s45Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (s45Var == null) {
            i3 = -1;
        } else {
            i3 = s45Var.a;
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
        i75.a(i75.i, i, iArr);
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
        i55 i55Var = this.H;
        if (i55Var != null) {
            this.I = cyb.p1(this.J / 255.0f, i55Var.b);
            this.K = cyb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
