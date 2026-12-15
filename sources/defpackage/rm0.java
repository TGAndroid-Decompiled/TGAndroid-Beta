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
public class rm0 extends z35 implements oxb {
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
    public w45 Q;
    public w45 R;
    public boolean S;
    public final qm0 T;
    public lm0 U;
    public boolean V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public boolean a0;
    public int b0;
    public d4e c0;
    public boolean d0;
    public b55 e0;
    public final b55 f;
    public boolean f0;
    public final om0 g0;
    public final b55 h;
    public mm0 h0;
    public nm0 i0;
    public pm0 j0;
    public final b55 n;
    public b55 r;
    public jm0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int O = xyb.b;
    public final z45 P = new z45();

    public rm0(b55 b55Var, b55 b55Var2, b55 b55Var3) {
        qm0 qm0Var = new qm0();
        this.T = qm0Var;
        this.Z = 1.0f;
        this.b0 = j45.I;
        this.d0 = true;
        this.g0 = new om0(this);
        this.f = b55Var;
        this.h = b55Var2;
        this.n = b55Var3;
        a55 a55Var = this.b;
        if (!a55Var.a) {
            b55Var = b55Var3;
        } else if (!this.a0 || !a55Var.b || Build.VERSION.SDK_INT < 33) {
            b55Var = b55Var2;
        }
        this.r = b55Var;
        qm0Var.i = bm.O(1.0f);
        qm0Var.j = bm.O(0.6666667f);
        this.W = bm.O(1.0f);
        this.X = 0.0f;
        this.Y = bm.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (c8f.a(fArr)) {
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

    public static b55 w(b55 b55Var) {
        while (b55Var instanceof l55) {
            b55Var = ((l55) b55Var).a;
        }
        return b55Var;
    }

    @Override
    public final void a() {
        d4e p = p();
        pm0 pm0Var = this.j0;
        if (p == pm0Var && pm0Var != null) {
            pm0Var.e();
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
        b55 b55Var;
        int i = xyb.b;
        if (this.O != i) {
            this.O = i;
            try {
                updateColors();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        int i2 = j45.I;
        if (this.b0 != i2) {
            this.b0 = i2;
            a55 f = j45.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        qm0 qm0Var = this.T;
        if (!qm0Var.m.isEmpty()) {
            d4e p = p();
            b55 b55Var2 = this.r;
            if (p == this.j0 && !canvas.isHardwareAccelerated()) {
                b55 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof k55) && (b55Var = ((k55) w).a) != null) {
                    w = w(b55Var);
                }
                b55Var2 = w;
                p = k(b55Var2);
            }
            p.b(canvas, b55Var2);
            float f2 = this.c / 255.0f;
            Rect rect = qm0Var.m;
            boolean e2 = qm0Var.e();
            z45 z45Var = this.P;
            if (e2) {
                Path path = qm0Var.k;
                long j = qm0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                w45 n = n();
                z45Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        z45Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            z45Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            z45Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            z45Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            z45Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, qm0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        d4e p = p();
        pm0 pm0Var = this.j0;
        if (p == pm0Var && pm0Var != null && !pm0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        pm0 pm0Var = this.j0;
        if (pm0Var != null) {
            pm0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(a55 a55Var) {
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
        qm0 qm0Var = this.T;
        boolean e = qm0Var.e();
        float[] fArr = qm0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(qm0Var.k);
                return;
            }
            RectF rectF = qm0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, qm0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        qm0 qm0Var = this.T;
        int i = qm0Var.d;
        rect.set(i, i, i, i);
        return qm0Var.e;
    }

    @Override
    public final void h() {
        pm0 pm0Var = this.j0;
        if (pm0Var != null) {
            pm0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        d4e p = p();
        pm0 pm0Var = this.j0;
        if (p == pm0Var && pm0Var != null) {
            return true;
        }
        return false;
    }

    public final d4e k(b55 b55Var) {
        b55 w = w(b55Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof g55)) {
            if (w instanceof f55) {
                mm0 mm0Var = this.h0;
                if (mm0Var == null) {
                    mm0 mm0Var2 = new mm0(this);
                    this.h0 = mm0Var2;
                    return mm0Var2;
                }
                return mm0Var;
            }
            nm0 nm0Var = this.i0;
            if (nm0Var == null) {
                nm0 nm0Var2 = new nm0(this);
                this.i0 = nm0Var2;
                return nm0Var2;
            }
            return nm0Var;
        }
        return this.g0;
    }

    public final Path m() {
        return this.T.k;
    }

    public final w45 n() {
        w45 w45Var;
        w45 w45Var2 = this.Q;
        if (w45Var2 != null) {
            return w45Var2;
        }
        w45 w45Var3 = this.R;
        if (w45Var3 == null) {
            boolean z = this.S;
            qm0 qm0Var = this.T;
            if (z) {
                float f = qm0Var.i;
                int i = this.E;
                w45Var = new w45(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + qm0Var.j) / 2.0f, hp2.f(0.5f, i, this.F));
            } else {
                w45Var = new w45(qm0Var.i, this.E, qm0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.R = w45Var;
            return w45Var;
        }
        return w45Var3;
    }

    public final void o() {
        pm0 pm0Var = this.j0;
        if (pm0Var != null) {
            pm0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        qm0 qm0Var = this.T;
        qm0Var.a.set(rect);
        qm0Var.a();
        o();
    }

    public final d4e p() {
        boolean z;
        pm0 pm0Var;
        b55 b55Var;
        boolean z2 = true;
        if (this.d0) {
            a55 a55Var = this.b;
            if (!a55Var.a) {
                b55Var = this.n;
            } else if (this.a0 && a55Var.b && Build.VERSION.SDK_INT >= 33) {
                b55Var = this.f;
            } else {
                b55Var = this.h;
            }
            if (this.r != b55Var) {
                this.r = b55Var;
                pm0 pm0Var2 = this.j0;
                if (pm0Var2 != null) {
                    pm0Var2.h = true;
                }
            }
        }
        b55 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        d4e d4eVar = this.c0;
        if (d4eVar != null && !this.d0 && this.e0 == w && this.f0 == z) {
            return d4eVar;
        }
        this.d0 = false;
        this.e0 = w;
        this.f0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof sm0) && !(w instanceof g55) && !(w instanceof f55)) {
            pm0 pm0Var3 = this.j0;
            pm0Var = pm0Var3;
            if (pm0Var3 == null) {
                pm0 pm0Var4 = new pm0(this);
                pm0Var4.g(this.s);
                pm0Var4.f(this.c / 255.0f);
                pm0Var4.d();
                this.j0 = pm0Var4;
                pm0Var = pm0Var4;
            }
        } else {
            pm0Var = k(w);
        }
        pm0 pm0Var5 = this.j0;
        if (pm0Var5 != null) {
            if (pm0Var != pm0Var5 || !this.a0 || !this.b.b || i < 33) {
                z2 = false;
            }
            pm0Var5.h(z2);
        }
        d4e d4eVar2 = this.c0;
        if (d4eVar2 != pm0Var && d4eVar2 != null) {
            d4eVar2.a();
        }
        this.c0 = pm0Var;
        return pm0Var;
    }

    public final void q(jm0 jm0Var) {
        this.w = jm0Var;
        if (this.J < 0.0f) {
            this.J = this.W;
            this.K = this.X;
            this.L = this.Y;
        }
        updateColors();
        if (jm0Var instanceof um0) {
            um0 um0Var = (um0) jm0Var;
            float i0 = um0Var.i0();
            float O = um0Var.O();
            qm0 qm0Var = this.T;
            qm0Var.i = i0;
            qm0Var.j = O;
            this.R = null;
            float W0 = um0Var.W0();
            float T = um0Var.T();
            float r0 = um0Var.r0();
            this.W = W0;
            this.X = T;
            this.Y = r0;
        }
    }

    public final void r(int i) {
        qm0 qm0Var = this.T;
        if (qm0Var.d != i) {
            qm0Var.d = i;
            qm0Var.a();
            o();
        }
    }

    public final void s(float f) {
        qm0 qm0Var = this.T;
        Arrays.fill(qm0Var.b, f);
        Arrays.fill(qm0Var.c, f);
        qm0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        qm0 qm0Var = this.T;
        float[] fArr = qm0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        qm0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        qm0 qm0Var = this.T;
        float[] fArr = qm0Var.b;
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
        float[] fArr2 = qm0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        qm0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.O = xyb.b;
        jm0 jm0Var = this.w;
        if (jm0Var != null) {
            if (jm0Var instanceof km0) {
                ((km0) jm0Var).d();
            }
            this.y = this.w.K1();
            this.x = this.w.h1();
            this.E = this.w.M();
            this.F = this.w.A0();
            this.G = this.w.g1();
            this.H = this.w.j0();
            this.I = this.w.c1();
            jm0 jm0Var2 = this.w;
            if (jm0Var2 instanceof um0) {
                um0 um0Var = (um0) jm0Var2;
                float W0 = um0Var.W0();
                float T = um0Var.T();
                float r0 = um0Var.r0();
                this.W = W0;
                this.X = T;
                this.Y = r0;
            } else if (jm0Var2.K0() >= 0.0f) {
                float K0 = this.w.K0();
                float J0 = this.w.J0();
                this.W = K0;
                this.X = 0.0f;
                this.Y = J0;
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
            pm0 pm0Var = this.j0;
            if (pm0Var != null) {
                pm0Var.h = true;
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
