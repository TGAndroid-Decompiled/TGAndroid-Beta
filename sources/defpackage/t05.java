package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class t05 extends c05 {
    public u05 E;
    public u05 F;
    public u05 G;
    public g15 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final e15 f;
    public final o05 h;
    public final ise n;
    public final ise r;
    public ise s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public t05(e15 e15Var) {
        o05 o05Var;
        boolean z;
        ise p05Var;
        u05 u05Var = u05.b;
        this.E = u05Var;
        this.F = u05Var;
        this.G = u05Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = e15Var;
        if (e15Var instanceof o05) {
            o05Var = (o05) e15Var;
        } else {
            o05Var = null;
        }
        this.h = o05Var;
        if (e15Var instanceof i15) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                p05Var = new q05(this);
            } else {
                p05Var = new p05(this, false);
            }
            this.n = p05Var;
            this.r = p05Var;
        } else if (i >= 33) {
            this.n = new s05(this);
            this.r = new q05(this);
        } else if (i >= 31) {
            this.n = new r05(this);
            this.r = new q05(this);
        } else {
            this.n = new p05(this, true);
            this.r = new p05(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t05.draw(android.graphics.Canvas):void");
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
    public final void g(d15 d15Var) {
        ise iseVar;
        boolean z = d15Var.a;
        ise iseVar2 = this.r;
        if (z) {
            iseVar = this.n;
        } else {
            iseVar = iseVar2;
        }
        ise iseVar3 = this.s;
        if (iseVar3 != iseVar) {
            if (iseVar3 != null) {
                iseVar3.b();
            }
            this.s = iseVar;
            iseVar.e(this.c / 255.0f);
            if (this.s == iseVar2) {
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
        ise iseVar = this.s;
        iseVar.getClass();
        return !(iseVar instanceof p05);
    }

    public final LinearGradient l(u05 u05Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (u05Var == null) {
            i3 = -1;
        } else {
            i3 = u05Var.a;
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
        f35.a(f35.i, i, iArr);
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
        g15 g15Var = this.H;
        if (g15Var != null) {
            this.I = xrb.p1(this.J / 255.0f, g15Var.b);
            this.K = xrb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
