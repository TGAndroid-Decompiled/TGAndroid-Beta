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
public class cn0 extends z25 implements tue {
    private static Path l0 = new Path();
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public float N;
    public int O;
    public int P;
    public w35 S;
    public w35 T;
    public boolean U;
    public final bn0 V;
    public wm0 W;
    public boolean X;
    public float Y;
    public float Z;
    public float a0;
    public boolean b0;
    public int c0;
    public t3h d0;
    public boolean e0;
    public final b45 f;
    public b45 f0;
    public boolean g0;
    public final b45 h;
    public final zm0 h0;
    public xm0 i0;
    public ym0 j0;
    public an0 k0;
    public final b45 n;
    public b45 r;
    public um0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float M = -1.0f;
    public int Q = bwe.b;
    public final z35 R = new z35();

    public cn0(b45 b45Var, b45 b45Var2, b45 b45Var3) {
        bn0 bn0Var = new bn0();
        this.V = bn0Var;
        this.a0 = 1.0f;
        this.c0 = j35.I;
        this.e0 = true;
        this.h0 = new zm0(this);
        this.f = b45Var;
        this.h = b45Var2;
        this.n = b45Var3;
        a45 a45Var = this.b;
        if (!a45Var.a) {
            b45Var = b45Var3;
        } else if (!this.b0 || !a45Var.b || Build.VERSION.SDK_INT < 33) {
            b45Var = b45Var2;
        }
        this.r = b45Var;
        bn0Var.i = pm.O(1.0f);
        bn0Var.j = pm.O(0.6666667f);
        this.Y = pm.O(1.0f);
        this.Z = pm.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (q7i.a(fArr)) {
            outline.setRoundRect(rect, Math.min(fArr[0], Math.min(rect.width(), rect.height()) / 2.0f));
            return;
        }
        Path path = l0;
        if (path == null) {
            l0 = new Path();
        } else {
            path.rewind();
        }
        l0.addRoundRect(rect.left, rect.top, rect.right, rect.bottom, fArr, Path.Direction.CW);
        outline.setConvexPath(l0);
    }

    public static b45 w(b45 b45Var) {
        while (b45Var instanceof l45) {
            b45Var = ((l45) b45Var).a;
        }
        return b45Var;
    }

    @Override
    public final void a() {
        t3h p = p();
        an0 an0Var = this.k0;
        if (p == an0Var && an0Var != null) {
            an0Var.e();
        }
    }

    @Override
    public final void b(Rect rect) {
        rect.set(this.V.m);
    }

    @Override
    public final int c() {
        return this.O;
    }

    @Override
    public final int d() {
        return this.P;
    }

    @Override
    public void draw(Canvas canvas) {
        b45 b45Var;
        int i = bwe.b;
        if (this.Q != i) {
            this.Q = i;
            try {
                updateColors();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        int i2 = j35.I;
        if (this.c0 != i2) {
            this.c0 = i2;
            a45 f = j35.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        bn0 bn0Var = this.V;
        if (!bn0Var.m.isEmpty()) {
            t3h p = p();
            b45 b45Var2 = this.r;
            if (p == this.k0 && !canvas.isHardwareAccelerated()) {
                b45 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof k45) && (b45Var = ((k45) w).a) != null) {
                    w = w(b45Var);
                }
                b45Var2 = w;
                p = k(b45Var2);
            }
            p.b(canvas, b45Var2);
            float f2 = this.c / 255.0f;
            Rect rect = bn0Var.m;
            boolean e2 = bn0Var.e();
            z35 z35Var = this.R;
            if (e2) {
                Path path = bn0Var.k;
                long j = bn0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                w35 n = n();
                z35Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        z35Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            z35Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            z35Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            z35Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            z35Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, bn0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        t3h p = p();
        an0 an0Var = this.k0;
        if (p == an0Var && an0Var != null && !an0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        an0 an0Var = this.k0;
        if (an0Var != null) {
            an0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(a45 a45Var) {
        this.e0 = true;
        updateColors();
        invalidateSelf();
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void getOutline(Outline outline) {
        bn0 bn0Var = this.V;
        boolean e = bn0Var.e();
        float[] fArr = bn0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(bn0Var.k);
                return;
            }
            RectF rectF = bn0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, bn0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        bn0 bn0Var = this.V;
        int i = bn0Var.d;
        rect.set(i, i, i, i);
        return bn0Var.e;
    }

    @Override
    public final void h() {
        an0 an0Var = this.k0;
        if (an0Var != null) {
            an0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        t3h p = p();
        an0 an0Var = this.k0;
        if (p == an0Var && an0Var != null) {
            return true;
        }
        return false;
    }

    public final t3h k(b45 b45Var) {
        b45 w = w(b45Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof g45)) {
            if (w instanceof f45) {
                xm0 xm0Var = this.i0;
                if (xm0Var == null) {
                    xm0 xm0Var2 = new xm0(this);
                    this.i0 = xm0Var2;
                    return xm0Var2;
                }
                return xm0Var;
            }
            ym0 ym0Var = this.j0;
            if (ym0Var == null) {
                ym0 ym0Var2 = new ym0(this);
                this.j0 = ym0Var2;
                return ym0Var2;
            }
            return ym0Var;
        }
        return this.h0;
    }

    public final Path m() {
        return this.V.k;
    }

    public final w35 n() {
        w35 w35Var;
        w35 w35Var2 = this.S;
        if (w35Var2 != null) {
            return w35Var2;
        }
        w35 w35Var3 = this.T;
        if (w35Var3 == null) {
            boolean z = this.U;
            bn0 bn0Var = this.V;
            if (z) {
                float f = bn0Var.i;
                int i = this.H;
                w35Var = new w35(0.0f, 0, 0.0f, 0, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f, (f + bn0Var.j) / 2.0f, en2.f(0.5f, i, this.I));
            } else {
                w35Var = new w35(bn0Var.i, this.H, bn0Var.j, this.I, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.T = w35Var;
            return w35Var;
        }
        return w35Var3;
    }

    public final void o() {
        an0 an0Var = this.k0;
        if (an0Var != null) {
            an0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        bn0 bn0Var = this.V;
        bn0Var.a.set(rect);
        bn0Var.a();
        o();
    }

    public final t3h p() {
        boolean z;
        an0 an0Var;
        b45 b45Var;
        boolean z2 = true;
        if (this.e0) {
            a45 a45Var = this.b;
            if (!a45Var.a) {
                b45Var = this.n;
            } else if (this.b0 && a45Var.b && Build.VERSION.SDK_INT >= 33) {
                b45Var = this.f;
            } else {
                b45Var = this.h;
            }
            if (this.r != b45Var) {
                this.r = b45Var;
                an0 an0Var2 = this.k0;
                if (an0Var2 != null) {
                    an0Var2.h = true;
                }
            }
        }
        b45 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        t3h t3hVar = this.d0;
        if (t3hVar != null && !this.e0 && this.f0 == w && this.g0 == z) {
            return t3hVar;
        }
        this.e0 = false;
        this.f0 = w;
        this.g0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof dn0) && !(w instanceof g45) && !(w instanceof f45)) {
            an0 an0Var3 = this.k0;
            an0Var = an0Var3;
            if (an0Var3 == null) {
                an0 an0Var4 = new an0(this);
                an0Var4.g(this.s);
                an0Var4.f(this.c / 255.0f);
                an0Var4.d();
                this.k0 = an0Var4;
                an0Var = an0Var4;
            }
        } else {
            an0Var = k(w);
        }
        an0 an0Var5 = this.k0;
        if (an0Var5 != null) {
            if (an0Var != an0Var5 || !this.b0 || !this.b.b || i < 33) {
                z2 = false;
            }
            an0Var5.h(z2);
        }
        t3h t3hVar2 = this.d0;
        if (t3hVar2 != an0Var && t3hVar2 != null) {
            t3hVar2.a();
        }
        this.d0 = an0Var;
        return an0Var;
    }

    public final void q(um0 um0Var) {
        this.w = um0Var;
        if (this.M < 0.0f) {
            this.M = this.Y;
            this.N = this.Z;
        }
        updateColors();
        if (um0Var instanceof hn0) {
            hn0 hn0Var = (hn0) um0Var;
            float f = hn0Var.f;
            float f2 = hn0Var.h;
            bn0 bn0Var = this.V;
            bn0Var.i = f;
            bn0Var.j = f2;
            this.T = null;
            float c = hn0Var.c();
            float b = hn0Var.b();
            this.Y = c;
            this.Z = b;
        }
    }

    public final void r(int i) {
        bn0 bn0Var = this.V;
        if (bn0Var.d != i) {
            bn0Var.d = i;
            bn0Var.a();
            o();
        }
    }

    public final void s(float f) {
        bn0 bn0Var = this.V;
        Arrays.fill(bn0Var.b, f);
        Arrays.fill(bn0Var.c, f);
        bn0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        bn0 bn0Var = this.V;
        float[] fArr = bn0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        bn0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        bn0 bn0Var = this.V;
        float[] fArr = bn0Var.b;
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
        float[] fArr2 = bn0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        bn0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.Q = bwe.b;
        um0 um0Var = this.w;
        if (um0Var != null) {
            if (um0Var instanceof vm0) {
                ((vm0) um0Var).d();
            }
            this.y = this.w.j();
            this.x = this.w.o1();
            this.H = this.w.a0();
            this.I = this.w.C0();
            this.J = this.w.f1();
            this.K = this.w.y0();
            this.L = this.w.c1();
            um0 um0Var2 = this.w;
            if (um0Var2 instanceof hn0) {
                hn0 hn0Var = (hn0) um0Var2;
                float c = hn0Var.c();
                float b = hn0Var.b();
                this.Y = c;
                this.Z = b;
            } else if (um0Var2.H0() >= 0.0f) {
                float H0 = this.w.H0();
                float D0 = this.w.D0();
                this.Y = H0;
                this.Z = D0;
            } else {
                float f = this.M;
                if (f >= 0.0f) {
                    float f2 = this.N;
                    this.Y = f;
                    this.Z = f2;
                }
            }
            this.T = null;
            an0 an0Var = this.k0;
            if (an0Var != null) {
                an0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.V.f = i;
        o();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
