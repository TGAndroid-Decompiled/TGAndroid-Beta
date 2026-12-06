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
public class lm0 extends i25 implements kvb {
    private static Path k0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public float L;
    public int M;
    public int N;
    public g35 Q;
    public g35 R;
    public boolean S;
    public final km0 T;
    public fm0 U;
    public boolean V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public boolean a0;
    public int b0;
    public z1e c0;
    public boolean d0;
    public l35 e0;
    public final l35 f;
    public boolean f0;
    public final im0 g0;
    public final l35 h;
    public gm0 h0;
    public hm0 i0;
    public jm0 j0;
    public final l35 n;
    public l35 r;
    public dm0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int O = qwb.b;
    public final j35 P = new j35();

    public lm0(l35 l35Var, l35 l35Var2, l35 l35Var3) {
        km0 km0Var = new km0();
        this.T = km0Var;
        this.Z = 1.0f;
        this.b0 = t25.I;
        this.d0 = true;
        this.g0 = new im0(this);
        this.f = l35Var;
        this.h = l35Var2;
        this.n = l35Var3;
        k35 k35Var = this.b;
        if (!k35Var.a) {
            l35Var = l35Var3;
        } else if (!this.a0 || !k35Var.b || Build.VERSION.SDK_INT < 33) {
            l35Var = l35Var2;
        }
        this.r = l35Var;
        km0Var.i = ul.O(1.0f);
        km0Var.j = ul.O(0.6666667f);
        this.W = ul.O(1.0f);
        this.X = 0.0f;
        this.Y = ul.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (s5f.a(fArr)) {
            outline.setRoundRect(rect, Math.min(fArr[0], Math.min(rect.width(), rect.height()) / 2.0f));
            return;
        }
        Path path = k0;
        if (path == null) {
            k0 = new Path();
        } else {
            path.rewind();
        }
        k0.addRoundRect(rect.left, rect.top, rect.right, rect.bottom, fArr, Path.Direction.CW);
        outline.setConvexPath(k0);
    }

    public static l35 w(l35 l35Var) {
        while (l35Var instanceof r35) {
            l35Var = ((r35) l35Var).a;
        }
        return l35Var;
    }

    @Override
    public final void a() {
        z1e p = p();
        jm0 jm0Var = this.j0;
        if (p == jm0Var && jm0Var != null) {
            jm0Var.e();
        }
    }

    @Override
    public final void b(Rect rect) {
        rect.set(this.T.m);
    }

    @Override
    public final int c() {
        return this.M;
    }

    @Override
    public final int d() {
        return this.N;
    }

    @Override
    public void draw(Canvas canvas) {
        l35 l35Var;
        int i = qwb.b;
        if (this.O != i) {
            this.O = i;
            try {
                updateColors();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        int i2 = t25.I;
        if (this.b0 != i2) {
            this.b0 = i2;
            k35 f = t25.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        km0 km0Var = this.T;
        if (!km0Var.m.isEmpty()) {
            z1e p = p();
            l35 l35Var2 = this.r;
            if (p == this.j0 && !canvas.isHardwareAccelerated()) {
                l35 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof q35) && (l35Var = ((q35) w).a) != null) {
                    w = w(l35Var);
                }
                l35Var2 = w;
                p = k(l35Var2);
            }
            p.b(canvas, l35Var2);
            float f2 = this.c / 255.0f;
            Rect rect = km0Var.m;
            boolean e2 = km0Var.e();
            j35 j35Var = this.P;
            if (e2) {
                Path path = km0Var.k;
                long j = km0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                g35 n = n();
                j35Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        j35Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            j35Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            j35Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            j35Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            j35Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, km0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        z1e p = p();
        jm0 jm0Var = this.j0;
        if (p == jm0Var && jm0Var != null && !jm0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        jm0 jm0Var = this.j0;
        if (jm0Var != null) {
            jm0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(k35 k35Var) {
        this.d0 = true;
        updateColors();
        invalidateSelf();
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void getOutline(Outline outline) {
        km0 km0Var = this.T;
        boolean e = km0Var.e();
        float[] fArr = km0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(km0Var.k);
                return;
            }
            RectF rectF = km0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, km0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        km0 km0Var = this.T;
        int i = km0Var.d;
        rect.set(i, i, i, i);
        return km0Var.e;
    }

    @Override
    public final void h() {
        jm0 jm0Var = this.j0;
        if (jm0Var != null) {
            jm0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        z1e p = p();
        jm0 jm0Var = this.j0;
        if (p == jm0Var && jm0Var != null) {
            return true;
        }
        return false;
    }

    public final z1e k(l35 l35Var) {
        l35 w = w(l35Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof n35)) {
            if (w instanceof m35) {
                gm0 gm0Var = this.h0;
                if (gm0Var == null) {
                    gm0 gm0Var2 = new gm0(this);
                    this.h0 = gm0Var2;
                    return gm0Var2;
                }
                return gm0Var;
            }
            hm0 hm0Var = this.i0;
            if (hm0Var == null) {
                hm0 hm0Var2 = new hm0(this);
                this.i0 = hm0Var2;
                return hm0Var2;
            }
            return hm0Var;
        }
        return this.g0;
    }

    public final Path m() {
        return this.T.k;
    }

    public final g35 n() {
        g35 g35Var;
        g35 g35Var2 = this.Q;
        if (g35Var2 != null) {
            return g35Var2;
        }
        g35 g35Var3 = this.R;
        if (g35Var3 == null) {
            boolean z = this.S;
            km0 km0Var = this.T;
            if (z) {
                float f = km0Var.i;
                int i = this.E;
                g35Var = new g35(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + km0Var.j) / 2.0f, qo2.f(0.5f, i, this.F));
            } else {
                g35Var = new g35(km0Var.i, this.E, km0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.R = g35Var;
            return g35Var;
        }
        return g35Var3;
    }

    public final void o() {
        jm0 jm0Var = this.j0;
        if (jm0Var != null) {
            jm0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        km0 km0Var = this.T;
        km0Var.a.set(rect);
        km0Var.a();
        o();
    }

    public final z1e p() {
        boolean z;
        jm0 jm0Var;
        l35 l35Var;
        boolean z2 = true;
        if (this.d0) {
            k35 k35Var = this.b;
            if (!k35Var.a) {
                l35Var = this.n;
            } else if (this.a0 && k35Var.b && Build.VERSION.SDK_INT >= 33) {
                l35Var = this.f;
            } else {
                l35Var = this.h;
            }
            if (this.r != l35Var) {
                this.r = l35Var;
                jm0 jm0Var2 = this.j0;
                if (jm0Var2 != null) {
                    jm0Var2.h = true;
                }
            }
        }
        l35 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        z1e z1eVar = this.c0;
        if (z1eVar != null && !this.d0 && this.e0 == w && this.f0 == z) {
            return z1eVar;
        }
        this.d0 = false;
        this.e0 = w;
        this.f0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof mm0) && !(w instanceof n35) && !(w instanceof m35)) {
            jm0 jm0Var3 = this.j0;
            jm0Var = jm0Var3;
            if (jm0Var3 == null) {
                jm0 jm0Var4 = new jm0(this);
                jm0Var4.g(this.s);
                jm0Var4.f(this.c / 255.0f);
                jm0Var4.d();
                this.j0 = jm0Var4;
                jm0Var = jm0Var4;
            }
        } else {
            jm0Var = k(w);
        }
        jm0 jm0Var5 = this.j0;
        if (jm0Var5 != null) {
            if (jm0Var != jm0Var5 || !this.a0 || !this.b.b || i < 33) {
                z2 = false;
            }
            jm0Var5.h(z2);
        }
        z1e z1eVar2 = this.c0;
        if (z1eVar2 != jm0Var && z1eVar2 != null) {
            z1eVar2.a();
        }
        this.c0 = jm0Var;
        return jm0Var;
    }

    public final void q(dm0 dm0Var) {
        this.w = dm0Var;
        if (this.J < 0.0f) {
            this.J = this.W;
            this.K = this.X;
            this.L = this.Y;
        }
        updateColors();
        if (dm0Var instanceof om0) {
            om0 om0Var = (om0) dm0Var;
            float l0 = om0Var.l0();
            float W = om0Var.W();
            km0 km0Var = this.T;
            km0Var.i = l0;
            km0Var.j = W;
            this.R = null;
            float h1 = om0Var.h1();
            float a0 = om0Var.a0();
            float u0 = om0Var.u0();
            this.W = h1;
            this.X = a0;
            this.Y = u0;
        }
    }

    public final void r(int i) {
        km0 km0Var = this.T;
        if (km0Var.d != i) {
            km0Var.d = i;
            km0Var.a();
            o();
        }
    }

    public final void s(float f) {
        km0 km0Var = this.T;
        Arrays.fill(km0Var.b, f);
        Arrays.fill(km0Var.c, f);
        km0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        km0 km0Var = this.T;
        float[] fArr = km0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        km0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        km0 km0Var = this.T;
        float[] fArr = km0Var.b;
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
        float[] fArr2 = km0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        km0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.O = qwb.b;
        dm0 dm0Var = this.w;
        if (dm0Var != null) {
            if (dm0Var instanceof em0) {
                ((em0) dm0Var).d();
            }
            this.y = this.w.a2();
            this.x = this.w.D1();
            this.E = this.w.U();
            this.F = this.w.D0();
            this.G = this.w.r1();
            this.H = this.w.s0();
            this.I = this.w.q1();
            dm0 dm0Var2 = this.w;
            if (dm0Var2 instanceof om0) {
                om0 om0Var = (om0) dm0Var2;
                float h1 = om0Var.h1();
                float a0 = om0Var.a0();
                float u0 = om0Var.u0();
                this.W = h1;
                this.X = a0;
                this.Y = u0;
            } else if (dm0Var2.G0() >= 0.0f) {
                float G0 = this.w.G0();
                float E0 = this.w.E0();
                this.W = G0;
                this.X = 0.0f;
                this.Y = E0;
            } else {
                float f = this.J;
                if (f >= 0.0f) {
                    float f2 = this.K;
                    float f3 = this.L;
                    this.W = f;
                    this.X = f2;
                    this.Y = f3;
                }
            }
            this.R = null;
            jm0 jm0Var = this.j0;
            if (jm0Var != null) {
                jm0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.T.f = i;
        o();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
