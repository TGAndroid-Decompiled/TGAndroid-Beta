package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class q15 extends z05 {
    public r15 E;
    public r15 F;
    public r15 G;
    public e25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final c25 f;
    public final l15 h;
    public final pte n;
    public final pte r;
    public pte s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public q15(c25 c25Var) {
        l15 l15Var;
        boolean z;
        pte m15Var;
        r15 r15Var = r15.b;
        this.E = r15Var;
        this.F = r15Var;
        this.G = r15Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = c25Var;
        if (c25Var instanceof l15) {
            l15Var = (l15) c25Var;
        } else {
            l15Var = null;
        }
        this.h = l15Var;
        if (c25Var instanceof g25) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                m15Var = new n15(this);
            } else {
                m15Var = new m15(this, false);
            }
            this.n = m15Var;
            this.r = m15Var;
        } else if (i >= 33) {
            this.n = new p15(this);
            this.r = new n15(this);
        } else if (i >= 31) {
            this.n = new o15(this);
            this.r = new n15(this);
        } else {
            this.n = new m15(this, true);
            this.r = new m15(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q15.draw(android.graphics.Canvas):void");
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
    public final void g(b25 b25Var) {
        pte pteVar;
        boolean z = b25Var.a;
        pte pteVar2 = this.r;
        if (z) {
            pteVar = this.n;
        } else {
            pteVar = pteVar2;
        }
        pte pteVar3 = this.s;
        if (pteVar3 != pteVar) {
            if (pteVar3 != null) {
                pteVar3.b();
            }
            this.s = pteVar;
            pteVar.e(this.c / 255.0f);
            if (this.s == pteVar2) {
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
        pte pteVar = this.s;
        pteVar.getClass();
        return !(pteVar instanceof m15);
    }

    public final LinearGradient l(r15 r15Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (r15Var == null) {
            i3 = -1;
        } else {
            i3 = r15Var.a;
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
        d45.a(d45.i, i, iArr);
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
        e25 e25Var = this.H;
        if (e25Var != null) {
            this.I = ctb.p1(this.J / 255.0f, e25Var.b);
            this.K = ctb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
