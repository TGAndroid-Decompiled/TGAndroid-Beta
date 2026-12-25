package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class oa5 extends y95 {
    public pa5 H;
    public pa5 I;
    public pa5 J;
    public fb5 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final ab5 f;
    public final ja5 h;
    public final fbf n;
    public final fbf r;
    public fbf s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public oa5(ab5 ab5Var) {
        ja5 ja5Var;
        boolean z;
        fbf ka5Var;
        pa5 pa5Var = pa5.b;
        this.H = pa5Var;
        this.I = pa5Var;
        this.J = pa5Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = ab5Var;
        if (ab5Var instanceof ja5) {
            ja5Var = (ja5) ab5Var;
        } else {
            ja5Var = null;
        }
        this.h = ja5Var;
        if (ab5Var instanceof hb5) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                ka5Var = new la5(this);
            } else {
                ka5Var = new ka5(this, false);
            }
            this.n = ka5Var;
            this.r = ka5Var;
        } else if (i >= 33) {
            this.n = new na5(this);
            this.r = new la5(this);
        } else if (i >= 31) {
            this.n = new ma5(this);
            this.r = new la5(this);
        } else {
            this.n = new ka5(this, true);
            this.r = new ka5(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa5.draw(android.graphics.Canvas):void");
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
    public final void g(za5 za5Var) {
        fbf fbfVar;
        boolean z = za5Var.a;
        fbf fbfVar2 = this.r;
        if (z) {
            fbfVar = this.n;
        } else {
            fbfVar = fbfVar2;
        }
        fbf fbfVar3 = this.s;
        if (fbfVar3 != fbfVar) {
            if (fbfVar3 != null) {
                fbfVar3.b();
            }
            this.s = fbfVar;
            fbfVar.e(this.c / 255.0f);
            if (this.s == fbfVar2) {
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
        fbf fbfVar = this.s;
        fbfVar.getClass();
        return !(fbfVar instanceof ka5);
    }

    public final LinearGradient l(pa5 pa5Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (pa5Var == null) {
            i3 = -1;
        } else {
            i3 = pa5Var.a;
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
        fd5.a(fd5.i, i, iArr);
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
        fb5 fb5Var = this.K;
        if (fb5Var != null) {
            this.L = d7c.q1(this.M / 255.0f, fb5Var.b);
            this.N = d7c.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
