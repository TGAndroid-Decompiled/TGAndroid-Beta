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
public class hm0 extends c25 implements evb {
    private static Path i0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public int L;
    public int M;
    public a35 P;
    public a35 Q;
    public boolean R;
    public final gm0 S;
    public bm0 T;
    public boolean U;
    public float V;
    public float W;
    public float X;
    public boolean Y;
    public int Z;
    public u1e a0;
    public boolean b0;
    public f35 c0;
    public boolean d0;
    public final em0 e0;
    public final f35 f;
    public cm0 f0;
    public dm0 g0;
    public final f35 h;
    public fm0 h0;
    public final f35 n;
    public f35 r;
    public zl0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int N = jwb.b;
    public final d35 O = new d35();

    public hm0(f35 f35Var, f35 f35Var2, f35 f35Var3) {
        gm0 gm0Var = new gm0();
        this.S = gm0Var;
        this.X = 1.0f;
        this.Z = n25.I;
        this.b0 = true;
        this.e0 = new em0(this);
        this.f = f35Var;
        this.h = f35Var2;
        this.n = f35Var3;
        e35 e35Var = this.b;
        if (!e35Var.a) {
            f35Var = f35Var3;
        } else if (!this.Y || !e35Var.b || Build.VERSION.SDK_INT < 33) {
            f35Var = f35Var2;
        }
        this.r = f35Var;
        gm0Var.i = pl.O(1.0f);
        gm0Var.j = pl.O(0.6666667f);
        this.V = pl.O(1.0f);
        this.W = pl.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (o5f.a(fArr)) {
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

    public static f35 w(f35 f35Var) {
        while (f35Var instanceof l35) {
            f35Var = ((l35) f35Var).a;
        }
        return f35Var;
    }

    @Override
    public final void a() {
        u1e p = p();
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
        f35 f35Var;
        int i = jwb.b;
        if (this.N != i) {
            this.N = i;
            try {
                updateColors();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        int i2 = n25.I;
        if (this.Z != i2) {
            this.Z = i2;
            e35 f = n25.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        gm0 gm0Var = this.S;
        if (!gm0Var.m.isEmpty()) {
            u1e p = p();
            f35 f35Var2 = this.r;
            if (p == this.h0 && !canvas.isHardwareAccelerated()) {
                f35 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof k35) && (f35Var = ((k35) w).a) != null) {
                    w = w(f35Var);
                }
                f35Var2 = w;
                p = k(f35Var2);
            }
            p.b(canvas, f35Var2);
            float f2 = this.c / 255.0f;
            Rect rect = gm0Var.m;
            boolean e2 = gm0Var.e();
            d35 d35Var = this.O;
            if (e2) {
                Path path = gm0Var.k;
                long j = gm0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                a35 n = n();
                d35Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        d35Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            d35Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            d35Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            d35Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            d35Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, gm0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        u1e p = p();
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
    public final void g(e35 e35Var) {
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
        u1e p = p();
        fm0 fm0Var = this.h0;
        if (p == fm0Var && fm0Var != null) {
            return true;
        }
        return false;
    }

    public final u1e k(f35 f35Var) {
        f35 w = w(f35Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof h35)) {
            if (w instanceof g35) {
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

    public final a35 n() {
        a35 a35Var;
        a35 a35Var2 = this.P;
        if (a35Var2 != null) {
            return a35Var2;
        }
        a35 a35Var3 = this.Q;
        if (a35Var3 == null) {
            boolean z = this.R;
            gm0 gm0Var = this.S;
            if (z) {
                float f = gm0Var.i;
                int i = this.E;
                a35Var = new a35(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + gm0Var.j) / 2.0f, mo2.f(0.5f, i, this.F));
            } else {
                a35Var = new a35(gm0Var.i, this.E, gm0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.Q = a35Var;
            return a35Var;
        }
        return a35Var3;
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

    public final u1e p() {
        boolean z;
        fm0 fm0Var;
        f35 f35Var;
        boolean z2 = true;
        if (this.b0) {
            e35 e35Var = this.b;
            if (!e35Var.a) {
                f35Var = this.n;
            } else if (this.Y && e35Var.b && Build.VERSION.SDK_INT >= 33) {
                f35Var = this.f;
            } else {
                f35Var = this.h;
            }
            if (this.r != f35Var) {
                this.r = f35Var;
                fm0 fm0Var2 = this.h0;
                if (fm0Var2 != null) {
                    fm0Var2.h = true;
                }
            }
        }
        f35 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        u1e u1eVar = this.a0;
        if (u1eVar != null && !this.b0 && this.c0 == w && this.d0 == z) {
            return u1eVar;
        }
        this.b0 = false;
        this.c0 = w;
        this.d0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof im0) && !(w instanceof h35) && !(w instanceof g35)) {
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
        u1e u1eVar2 = this.a0;
        if (u1eVar2 != fm0Var && u1eVar2 != null) {
            u1eVar2.a();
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
        this.N = jwb.b;
        zl0 zl0Var = this.w;
        if (zl0Var != null) {
            if (zl0Var instanceof am0) {
                ((am0) zl0Var).d();
            }
            this.y = this.w.Q1();
            this.x = this.w.t1();
            this.E = this.w.V();
            this.F = this.w.w0();
            this.G = this.w.q1();
            this.H = this.w.m0();
            this.I = this.w.n1();
            zl0 zl0Var2 = this.w;
            if (zl0Var2 instanceof mm0) {
                mm0 mm0Var = (mm0) zl0Var2;
                float c = mm0Var.c();
                float b = mm0Var.b();
                this.V = c;
                this.W = b;
            } else if (zl0Var2.C0() >= 0.0f) {
                float C0 = this.w.C0();
                float x0 = this.w.x0();
                this.V = C0;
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
