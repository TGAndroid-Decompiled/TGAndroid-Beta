package defpackage;

import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
public final class s45 extends c45 {
    public t45 E;
    public t45 F;
    public t45 G;
    public j55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final e55 f;
    public final n45 h;
    public final ize n;
    public final ize r;
    public ize s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public s45(e55 e55Var) {
        n45 n45Var;
        boolean z;
        ize o45Var;
        t45 t45Var = t45.b;
        this.E = t45Var;
        this.F = t45Var;
        this.G = t45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = e55Var;
        if (e55Var instanceof n45) {
            n45Var = (n45) e55Var;
        } else {
            n45Var = null;
        }
        this.h = n45Var;
        if (e55Var instanceof l55) {
            z = true;
        } else {
            z = true;
        }
        int i = Build.VERSION.SDK_INT;
        if (z) {
            if (i >= 29) {
                o45Var = new p45(this);
            } else {
                o45Var = new o45(this, false);
            }
            this.n = o45Var;
            this.r = o45Var;
        } else if (i >= 33) {
            this.n = new r45(this);
            this.r = new p45(this);
        } else if (i >= 31) {
            this.n = new q45(this);
            this.r = new p45(this);
        } else {
            this.n = new o45(this, true);
            this.r = new o45(this, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.draw(android.graphics.Canvas):void");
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
    public final void g(d55 d55Var) {
        ize izeVar;
        boolean z = d55Var.a;
        ize izeVar2 = this.r;
        if (z) {
            izeVar = this.n;
        } else {
            izeVar = izeVar2;
        }
        ize izeVar3 = this.s;
        if (izeVar3 != izeVar) {
            if (izeVar3 != null) {
                izeVar3.b();
            }
            this.s = izeVar;
            izeVar.e(this.c / 255.0f);
            if (this.s == izeVar2) {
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
        ize izeVar = this.s;
        izeVar.getClass();
        return !(izeVar instanceof o45);
    }

    public final LinearGradient l(t45 t45Var, float f, float f2, int i, int i2) {
        int i3;
        boolean z;
        if (t45Var == null) {
            i3 = -1;
        } else {
            i3 = t45Var.a;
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
        j75.a(j75.i, i, iArr);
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
        j55 j55Var = this.H;
        if (j55Var != null) {
            this.I = eyb.p1(this.J / 255.0f, j55Var.b);
            this.K = eyb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
