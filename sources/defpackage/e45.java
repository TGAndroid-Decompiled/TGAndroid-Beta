package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class e45 extends n35 {
    public f45 E;
    public f45 F;
    public f45 G;
    public s45 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final q45 f;
    public final z35 h;
    public final xwe n;
    public final xwe r;
    public xwe s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public e45(q45 q45Var) {
        z35 z35Var;
        boolean z;
        xwe a45Var;
        f45 f45Var = f45.b;
        this.E = f45Var;
        this.F = f45Var;
        this.G = f45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = q45Var;
        if (q45Var instanceof z35) {
            z35Var = (z35) q45Var;
        } else {
            z35Var = null;
        }
        this.h = z35Var;
        if (q45Var instanceof u45) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                a45Var = new b45(this);
            } else {
                a45Var = new a45(this, false);
            }
            this.n = a45Var;
            this.r = a45Var;
        } else if (i >= 33) {
            this.n = new d45(this);
            this.r = new b45(this);
        } else if (i >= 31) {
            this.n = new c45(this);
            this.r = new b45(this);
        } else {
            this.n = new a45(this, true);
            this.r = new a45(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e45.draw(android.graphics.Canvas):void");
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
    public final void g(p45 p45Var) {
        xwe xweVar;
        boolean z = p45Var.a;
        xwe xweVar2 = this.r;
        if (z) {
            xweVar = this.n;
        } else {
            xweVar = xweVar2;
        }
        xwe xweVar3 = this.s;
        if (xweVar3 != xweVar) {
            if (xweVar3 != null) {
                xweVar3.b();
            }
            this.s = xweVar;
            xweVar.e(this.c / 255.0f);
            if (this.s == xweVar2) {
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
        xwe xweVar = this.s;
        xweVar.getClass();
        return !(xweVar instanceof a45);
    }

    public final LinearGradient l(f45 f45Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (f45Var == null) {
            i3 = -1;
        } else {
            i3 = f45Var.a;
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
        q65.a(q65.i, i, iArr);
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
        s45 s45Var = this.H;
        if (s45Var != null) {
            this.I = jwb.r1(this.J / 255.0f, s45Var.b);
            this.K = jwb.r1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
