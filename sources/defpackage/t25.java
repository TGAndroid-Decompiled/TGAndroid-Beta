package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class t25 extends c25 {
    public u25 E;
    public u25 F;
    public u25 G;
    public h35 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final f35 f;
    public final o25 h;
    public final ewe n;
    public final ewe r;
    public ewe s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public t25(f35 f35Var) {
        o25 o25Var;
        boolean z;
        ewe p25Var;
        u25 u25Var = u25.b;
        this.E = u25Var;
        this.F = u25Var;
        this.G = u25Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = f35Var;
        if (f35Var instanceof o25) {
            o25Var = (o25) f35Var;
        } else {
            o25Var = null;
        }
        this.h = o25Var;
        if (f35Var instanceof j35) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                p25Var = new q25(this);
            } else {
                p25Var = new p25(this, false);
            }
            this.n = p25Var;
            this.r = p25Var;
        } else if (i >= 33) {
            this.n = new s25(this);
            this.r = new q25(this);
        } else if (i >= 31) {
            this.n = new r25(this);
            this.r = new q25(this);
        } else {
            this.n = new p25(this, true);
            this.r = new p25(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t25.draw(android.graphics.Canvas):void");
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
    public final void g(e35 e35Var) {
        ewe eweVar;
        boolean z = e35Var.a;
        ewe eweVar2 = this.r;
        if (z) {
            eweVar = this.n;
        } else {
            eweVar = eweVar2;
        }
        ewe eweVar3 = this.s;
        if (eweVar3 != eweVar) {
            if (eweVar3 != null) {
                eweVar3.b();
            }
            this.s = eweVar;
            eweVar.e(this.c / 255.0f);
            if (this.s == eweVar2) {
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
        ewe eweVar = this.s;
        eweVar.getClass();
        return !(eweVar instanceof p25);
    }

    public final LinearGradient l(u25 u25Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (u25Var == null) {
            i3 = -1;
        } else {
            i3 = u25Var.a;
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
        g55.a(g55.i, i, iArr);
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
        h35 h35Var = this.H;
        if (h35Var != null) {
            this.I = lvb.p1(this.J / 255.0f, h35Var.b);
            this.K = lvb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
