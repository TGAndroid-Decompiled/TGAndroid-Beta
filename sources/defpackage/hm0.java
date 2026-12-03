package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import j$.util.Objects;
import java.util.Arrays;
import java.util.HashSet;
public class hm0 extends u15 implements ptb {
    private static Path i0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public int L;
    public int M;
    public s25 P;
    public s25 Q;
    public boolean R;
    public final gm0 S;
    public bm0 T;
    public boolean U;
    public float V;
    public float W;
    public float X;
    public boolean Y;
    public int Z;
    public e0e a0;
    public boolean b0;
    public x25 c0;
    public boolean d0;
    public final em0 e0;
    public final x25 f;
    public cm0 f0;
    public dm0 g0;
    public final x25 h;
    public fm0 h0;
    public final x25 n;
    public x25 r;
    public zl0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int N = uub.b;
    public final v25 O = new v25();

    public hm0(x25 x25Var, x25 x25Var2, x25 x25Var3) {
        gm0 gm0Var = new gm0();
        this.S = gm0Var;
        this.X = 1.0f;
        this.Z = f25.I;
        this.b0 = true;
        this.e0 = new em0(this);
        this.f = x25Var;
        this.h = x25Var2;
        this.n = x25Var3;
        w25 w25Var = this.b;
        if (!w25Var.a) {
            x25Var = x25Var3;
        } else if (!this.Y || !w25Var.b || Build.VERSION.SDK_INT < 33) {
            x25Var = x25Var2;
        }
        this.r = x25Var;
        gm0Var.i = pl.O(1.0f);
        gm0Var.j = pl.O(0.6666667f);
        this.V = pl.O(1.0f);
        this.W = pl.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (t3f.a(fArr)) {
            outline.setRoundRect(rect, Math.min(fArr[0], Math.min(rect.width(), rect.height()) / 2.0f));
            return;
        }
        Path path = i0;
        if (path == null) {
            i0 = new Path();
        } else {
            path.rewind();
        }
        i0.addRoundRect(rect.left, rect.top, rect.right, rect.bottom, fArr, Path.Direction.CW);
        outline.setConvexPath(i0);
    }

    public static x25 w(x25 x25Var) {
        while (x25Var instanceof d35) {
            x25Var = ((d35) x25Var).a;
        }
        return x25Var;
    }

    @Override
    public final void a() {
        e0e p = p();
        fm0 fm0Var = this.h0;
        if (p == fm0Var && fm0Var != null) {
            fm0Var.e();
        }
    }

    @Override
    public final void b(Rect rect) {
        rect.set(this.S.m);
    }

    @Override
    public final int c() {
        return this.L;
    }

    @Override
    public final int d() {
        return this.M;
    }

    @Override
    public void draw(Canvas canvas) {
        x25 x25Var;
        int i = uub.b;
        if (this.N != i) {
            this.N = i;
            try {
                updateColors();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        int i2 = f25.I;
        if (this.Z != i2) {
            this.Z = i2;
            w25 f = f25.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        gm0 gm0Var = this.S;
        if (!gm0Var.m.isEmpty()) {
            e0e p = p();
            x25 x25Var2 = this.r;
            if (p == this.h0 && !canvas.isHardwareAccelerated()) {
                x25 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof c35) && (x25Var = ((c35) w).a) != null) {
                    w = w(x25Var);
                }
                x25Var2 = w;
                p = k(x25Var2);
            }
            p.b(canvas, x25Var2);
            float f2 = this.c / 255.0f;
            Rect rect = gm0Var.m;
            boolean e2 = gm0Var.e();
            v25 v25Var = this.O;
            if (e2) {
                Path path = gm0Var.k;
                long j = gm0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                s25 n = n();
                v25Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        v25Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            v25Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            v25Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            v25Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            v25Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, gm0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        e0e p = p();
        fm0 fm0Var = this.h0;
        if (p == fm0Var && fm0Var != null && !fm0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        fm0 fm0Var = this.h0;
        if (fm0Var != null) {
            fm0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(w25 w25Var) {
        this.b0 = true;
        updateColors();
        invalidateSelf();
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void getOutline(Outline outline) {
        gm0 gm0Var = this.S;
        boolean e = gm0Var.e();
        float[] fArr = gm0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(gm0Var.k);
                return;
            }
            RectF rectF = gm0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, gm0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        gm0 gm0Var = this.S;
        int i = gm0Var.d;
        rect.set(i, i, i, i);
        return gm0Var.e;
    }

    @Override
    public final void h() {
        fm0 fm0Var = this.h0;
        if (fm0Var != null) {
            fm0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        e0e p = p();
        fm0 fm0Var = this.h0;
        if (p == fm0Var && fm0Var != null) {
            return true;
        }
        return false;
    }

    public final e0e k(x25 x25Var) {
        x25 w = w(x25Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof z25)) {
            if (w instanceof y25) {
                cm0 cm0Var = this.f0;
                if (cm0Var == null) {
                    cm0 cm0Var2 = new cm0(this);
                    this.f0 = cm0Var2;
                    return cm0Var2;
                }
                return cm0Var;
            }
            dm0 dm0Var = this.g0;
            if (dm0Var == null) {
                dm0 dm0Var2 = new dm0(this);
                this.g0 = dm0Var2;
                return dm0Var2;
            }
            return dm0Var;
        }
        return this.e0;
    }

    public final Path m() {
        return this.S.k;
    }

    public final s25 n() {
        s25 s25Var;
        s25 s25Var2 = this.P;
        if (s25Var2 != null) {
            return s25Var2;
        }
        s25 s25Var3 = this.Q;
        if (s25Var3 == null) {
            boolean z = this.R;
            gm0 gm0Var = this.S;
            if (z) {
                float f = gm0Var.i;
                int i = this.E;
                s25Var = new s25(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + gm0Var.j) / 2.0f, mo2.f(0.5f, i, this.F));
            } else {
                s25Var = new s25(gm0Var.i, this.E, gm0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.Q = s25Var;
            return s25Var;
        }
        return s25Var3;
    }

    public final void o() {
        fm0 fm0Var = this.h0;
        if (fm0Var != null) {
            fm0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        gm0 gm0Var = this.S;
        gm0Var.a.set(rect);
        gm0Var.a();
        o();
    }

    public final e0e p() {
        boolean z;
        fm0 fm0Var;
        x25 x25Var;
        boolean z2 = true;
        if (this.b0) {
            w25 w25Var = this.b;
            if (!w25Var.a) {
                x25Var = this.n;
            } else if (this.Y && w25Var.b && Build.VERSION.SDK_INT >= 33) {
                x25Var = this.f;
            } else {
                x25Var = this.h;
            }
            if (this.r != x25Var) {
                this.r = x25Var;
                fm0 fm0Var2 = this.h0;
                if (fm0Var2 != null) {
                    fm0Var2.h = true;
                }
            }
        }
        x25 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        e0e e0eVar = this.a0;
        if (e0eVar != null && !this.b0 && this.c0 == w && this.d0 == z) {
            return e0eVar;
        }
        this.b0 = false;
        this.c0 = w;
        this.d0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof im0) && !(w instanceof z25) && !(w instanceof y25)) {
            fm0 fm0Var3 = this.h0;
            fm0Var = fm0Var3;
            if (fm0Var3 == null) {
                fm0 fm0Var4 = new fm0(this);
                fm0Var4.g(this.s);
                fm0Var4.f(this.c / 255.0f);
                fm0Var4.d();
                this.h0 = fm0Var4;
                fm0Var = fm0Var4;
            }
        } else {
            fm0Var = k(w);
        }
        fm0 fm0Var5 = this.h0;
        if (fm0Var5 != null) {
            if (fm0Var != fm0Var5 || !this.Y || !this.b.b || i < 33) {
                z2 = false;
            }
            fm0Var5.h(z2);
        }
        e0e e0eVar2 = this.a0;
        if (e0eVar2 != fm0Var && e0eVar2 != null) {
            e0eVar2.a();
        }
        this.a0 = fm0Var;
        return fm0Var;
    }

    public final void q(zl0 zl0Var) {
        this.w = zl0Var;
        if (this.J < 0.0f) {
            this.J = this.V;
            this.K = this.W;
        }
        updateColors();
        if (zl0Var instanceof mm0) {
            mm0 mm0Var = (mm0) zl0Var;
            float f = mm0Var.f;
            float f2 = mm0Var.h;
            gm0 gm0Var = this.S;
            gm0Var.i = f;
            gm0Var.j = f2;
            this.Q = null;
            float c = mm0Var.c();
            float b = mm0Var.b();
            this.V = c;
            this.W = b;
        }
    }

    public final void r(int i) {
        gm0 gm0Var = this.S;
        if (gm0Var.d != i) {
            gm0Var.d = i;
            gm0Var.a();
            o();
        }
    }

    public final void s(float f) {
        gm0 gm0Var = this.S;
        Arrays.fill(gm0Var.b, f);
        Arrays.fill(gm0Var.c, f);
        gm0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        gm0 gm0Var = this.S;
        float[] fArr = gm0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        gm0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        gm0 gm0Var = this.S;
        float[] fArr = gm0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        float f6 = 0.0f;
        if (z) {
            f5 = 0.0f;
        } else {
            f5 = f3;
        }
        fArr[5] = f5;
        fArr[4] = f5;
        if (!z) {
            f6 = f4;
        }
        fArr[7] = f6;
        fArr[6] = f6;
        float[] fArr2 = gm0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        gm0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.N = uub.b;
        zl0 zl0Var = this.w;
        if (zl0Var != null) {
            if (zl0Var instanceof am0) {
                ((am0) zl0Var).d();
            }
            this.y = this.w.Q1();
            this.x = this.w.x1();
            this.E = this.w.V();
            this.F = this.w.v0();
            this.G = this.w.p1();
            this.H = this.w.m0();
            this.I = this.w.m1();
            zl0 zl0Var2 = this.w;
            if (zl0Var2 instanceof mm0) {
                mm0 mm0Var = (mm0) zl0Var2;
                float c = mm0Var.c();
                float b = mm0Var.b();
                this.V = c;
                this.W = b;
            } else if (zl0Var2.B0() >= 0.0f) {
                float B0 = this.w.B0();
                float x0 = this.w.x0();
                this.V = B0;
                this.W = x0;
            } else {
                float f = this.J;
                if (f >= 0.0f) {
                    float f2 = this.K;
                    this.V = f;
                    this.W = f2;
                }
            }
            this.Q = null;
            fm0 fm0Var = this.h0;
            if (fm0Var != null) {
                fm0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.S.f = i;
        o();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
