package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class j25 extends s15 {
    public k25 E;
    public k25 F;
    public k25 G;
    public x25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final v25 f;
    public final e25 h;
    public final oue n;
    public final oue r;
    public oue s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public j25(v25 v25Var) {
        e25 e25Var;
        boolean z;
        oue f25Var;
        k25 k25Var = k25.b;
        this.E = k25Var;
        this.F = k25Var;
        this.G = k25Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = v25Var;
        if (v25Var instanceof e25) {
            e25Var = (e25) v25Var;
        } else {
            e25Var = null;
        }
        this.h = e25Var;
        if (v25Var instanceof z25) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                f25Var = new g25(this);
            } else {
                f25Var = new f25(this, false);
            }
            this.n = f25Var;
            this.r = f25Var;
        } else if (i >= 33) {
            this.n = new i25(this);
            this.r = new g25(this);
        } else if (i >= 31) {
            this.n = new h25(this);
            this.r = new g25(this);
        } else {
            this.n = new f25(this, true);
            this.r = new f25(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j25.draw(android.graphics.Canvas):void");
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
    public final void g(u25 u25Var) {
        oue oueVar;
        boolean z = u25Var.a;
        oue oueVar2 = this.r;
        if (z) {
            oueVar = this.n;
        } else {
            oueVar = oueVar2;
        }
        oue oueVar3 = this.s;
        if (oueVar3 != oueVar) {
            if (oueVar3 != null) {
                oueVar3.b();
            }
            this.s = oueVar;
            oueVar.e(this.c / 255.0f);
            if (this.s == oueVar2) {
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
        oue oueVar = this.s;
        oueVar.getClass();
        return !(oueVar instanceof f25);
    }

    public final LinearGradient l(k25 k25Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (k25Var == null) {
            i3 = -1;
        } else {
            i3 = k25Var.a;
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
        w45.a(w45.i, i, iArr);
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
        x25 x25Var = this.H;
        if (x25Var != null) {
            this.I = wtb.p1(this.J / 255.0f, x25Var.b);
            this.K = wtb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
