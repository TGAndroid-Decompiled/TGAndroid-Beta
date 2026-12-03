package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class l25 extends u15 {
    public m25 E;
    public m25 F;
    public m25 G;
    public z25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final x25 f;
    public final g25 h;
    public final oue n;
    public final oue r;
    public oue s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public l25(x25 x25Var) {
        g25 g25Var;
        boolean z;
        oue h25Var;
        m25 m25Var = m25.b;
        this.E = m25Var;
        this.F = m25Var;
        this.G = m25Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = x25Var;
        if (x25Var instanceof g25) {
            g25Var = (g25) x25Var;
        } else {
            g25Var = null;
        }
        this.h = g25Var;
        if (x25Var instanceof b35) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                h25Var = new i25(this);
            } else {
                h25Var = new h25(this, false);
            }
            this.n = h25Var;
            this.r = h25Var;
        } else if (i >= 33) {
            this.n = new k25(this);
            this.r = new i25(this);
        } else if (i >= 31) {
            this.n = new j25(this);
            this.r = new i25(this);
        } else {
            this.n = new h25(this, true);
            this.r = new h25(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l25.draw(android.graphics.Canvas):void");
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
    public final void g(w25 w25Var) {
        oue oueVar;
        boolean z = w25Var.a;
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
        return !(oueVar instanceof h25);
    }

    public final LinearGradient l(m25 m25Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (m25Var == null) {
            i3 = -1;
        } else {
            i3 = m25Var.a;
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
        y45.a(y45.i, i, iArr);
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
        z25 z25Var = this.H;
        if (z25Var != null) {
            this.I = wtb.p1(this.J / 255.0f, z25Var.b);
            this.K = wtb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
