package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class j65 extends t55 {
    public k65 H;
    public k65 I;
    public k65 J;
    public a75 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final v65 f;
    public final e65 h;
    public final iqh n;
    public final iqh r;
    public iqh s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public j65(v65 v65Var) {
        e65 e65Var;
        boolean z;
        iqh f65Var;
        k65 k65Var = k65.b;
        this.H = k65Var;
        this.I = k65Var;
        this.J = k65Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = v65Var;
        if (v65Var instanceof e65) {
            e65Var = (e65) v65Var;
        } else {
            e65Var = null;
        }
        this.h = e65Var;
        if (v65Var instanceof c75) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                f65Var = new g65(this);
            } else {
                f65Var = new f65(this, false);
            }
            this.n = f65Var;
            this.r = f65Var;
        } else if (i >= 33) {
            this.n = new i65(this);
            this.r = new g65(this);
        } else if (i >= 31) {
            this.n = new h65(this);
            this.r = new g65(this);
        } else {
            this.n = new f65(this, true);
            this.r = new f65(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j65.draw(android.graphics.Canvas):void");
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
    public final void g(u65 u65Var) {
        iqh iqhVar;
        boolean z = u65Var.a;
        iqh iqhVar2 = this.r;
        if (z) {
            iqhVar = this.n;
        } else {
            iqhVar = iqhVar2;
        }
        iqh iqhVar3 = this.s;
        if (iqhVar3 != iqhVar) {
            if (iqhVar3 != null) {
                iqhVar3.b();
            }
            this.s = iqhVar;
            iqhVar.e(this.c / 255.0f);
            if (this.s == iqhVar2) {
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
        iqh iqhVar = this.s;
        iqhVar.getClass();
        return !(iqhVar instanceof f65);
    }

    public final LinearGradient l(k65 k65Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (k65Var == null) {
            i3 = -1;
        } else {
            i3 = k65Var.a;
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
        a95.a(a95.i, i, iArr);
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
        a75 a75Var = this.K;
        if (a75Var != null) {
            this.L = yle.q1(this.M / 255.0f, a75Var.b);
            this.N = yle.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
