package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class h95 extends r85 {
    public i95 H;
    public i95 I;
    public i95 J;
    public y95 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final t95 f;
    public final c95 h;
    public final aaf n;
    public final aaf r;
    public aaf s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public h95(t95 t95Var) {
        c95 c95Var;
        boolean z;
        aaf d95Var;
        i95 i95Var = i95.b;
        this.H = i95Var;
        this.I = i95Var;
        this.J = i95Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = t95Var;
        if (t95Var instanceof c95) {
            c95Var = (c95) t95Var;
        } else {
            c95Var = null;
        }
        this.h = c95Var;
        if (t95Var instanceof aa5) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                d95Var = new e95(this);
            } else {
                d95Var = new d95(this, false);
            }
            this.n = d95Var;
            this.r = d95Var;
        } else if (i >= 33) {
            this.n = new g95(this);
            this.r = new e95(this);
        } else if (i >= 31) {
            this.n = new f95(this);
            this.r = new e95(this);
        } else {
            this.n = new d95(this, true);
            this.r = new d95(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h95.draw(android.graphics.Canvas):void");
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
    public final void g(s95 s95Var) {
        aaf aafVar;
        boolean z = s95Var.a;
        aaf aafVar2 = this.r;
        if (z) {
            aafVar = this.n;
        } else {
            aafVar = aafVar2;
        }
        aaf aafVar3 = this.s;
        if (aafVar3 != aafVar) {
            if (aafVar3 != null) {
                aafVar3.b();
            }
            this.s = aafVar;
            aafVar.e(this.c / 255.0f);
            if (this.s == aafVar2) {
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
        aaf aafVar = this.s;
        aafVar.getClass();
        return !(aafVar instanceof d95);
    }

    public final LinearGradient l(i95 i95Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (i95Var == null) {
            i3 = -1;
        } else {
            i3 = i95Var.a;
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
        zb5.a(zb5.i, i, iArr);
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
        y95 y95Var = this.K;
        if (y95Var != null) {
            this.L = j6c.p1(this.M / 255.0f, y95Var.b);
            this.N = j6c.p1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
