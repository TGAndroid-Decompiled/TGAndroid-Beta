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
public class hn0 extends r85 implements c6c {
    private static Path n0 = new Path();
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public float N;
    public float O;
    public int P;
    public int Q;
    public o95 T;
    public o95 U;
    public boolean V;
    public final gn0 W;
    public bn0 X;
    public boolean Y;
    public float Z;
    public float a0;
    public float b0;
    public float c0;
    public boolean d0;
    public int e0;
    public final t95 f;
    public ife f0;
    public boolean g0;
    public final t95 h;
    public t95 h0;
    public boolean i0;
    public final en0 j0;
    public cn0 k0;
    public dn0 l0;
    public fn0 m0;
    public final t95 n;
    public t95 r;
    public zm0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float M = -1.0f;
    public int R = m7c.b;
    public final r95 S = new r95();

    public hn0(t95 t95Var, t95 t95Var2, t95 t95Var3) {
        gn0 gn0Var = new gn0();
        this.W = gn0Var;
        this.c0 = 1.0f;
        this.e0 = b95.I;
        this.g0 = true;
        this.j0 = new en0(this);
        this.f = t95Var;
        this.h = t95Var2;
        this.n = t95Var3;
        s95 s95Var = this.b;
        if (!s95Var.a) {
            t95Var = t95Var3;
        } else if (!this.d0 || !s95Var.b || Build.VERSION.SDK_INT < 33) {
            t95Var = t95Var2;
        }
        this.r = t95Var;
        gn0Var.i = cm.O(1.0f);
        gn0Var.j = cm.O(0.6666667f);
        this.Z = cm.O(1.0f);
        this.a0 = 0.0f;
        this.b0 = cm.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (ljf.a(fArr)) {
            outline.setRoundRect(rect, Math.min(fArr[0], Math.min(rect.width(), rect.height()) / 2.0f));
            return;
        }
        Path path = n0;
        if (path == null) {
            n0 = new Path();
        } else {
            path.rewind();
        }
        n0.addRoundRect(rect.left, rect.top, rect.right, rect.bottom, fArr, Path.Direction.CW);
        outline.setConvexPath(n0);
    }

    public static t95 w(t95 t95Var) {
        while (t95Var instanceof da5) {
            t95Var = ((da5) t95Var).a;
        }
        return t95Var;
    }

    @Override
    public final void a() {
        ife p = p();
        fn0 fn0Var = this.m0;
        if (p == fn0Var && fn0Var != null) {
            fn0Var.e();
        }
    }

    @Override
    public final void b(Rect rect) {
        rect.set(this.W.m);
    }

    @Override
    public final int c() {
        return this.P;
    }

    @Override
    public final int d() {
        return this.Q;
    }

    @Override
    public void draw(Canvas canvas) {
        t95 t95Var;
        int i = m7c.b;
        if (this.R != i) {
            this.R = i;
            try {
                updateColors();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        int i2 = b95.I;
        if (this.e0 != i2) {
            this.e0 = i2;
            s95 f = b95.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        gn0 gn0Var = this.W;
        if (!gn0Var.m.isEmpty()) {
            ife p = p();
            t95 t95Var2 = this.r;
            if (p == this.m0 && !canvas.isHardwareAccelerated()) {
                t95 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof ca5) && (t95Var = ((ca5) w).a) != null) {
                    w = w(t95Var);
                }
                t95Var2 = w;
                p = k(t95Var2);
            }
            p.b(canvas, t95Var2);
            float f2 = this.c / 255.0f;
            Rect rect = gn0Var.m;
            boolean e2 = gn0Var.e();
            r95 r95Var = this.S;
            if (e2) {
                Path path = gn0Var.k;
                long j = gn0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                o95 n = n();
                r95Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        r95Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            r95Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            r95Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            r95Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            r95Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, gn0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        ife p = p();
        fn0 fn0Var = this.m0;
        if (p == fn0Var && fn0Var != null && !fn0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        fn0 fn0Var = this.m0;
        if (fn0Var != null) {
            fn0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(s95 s95Var) {
        this.g0 = true;
        updateColors();
        invalidateSelf();
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void getOutline(Outline outline) {
        gn0 gn0Var = this.W;
        boolean e = gn0Var.e();
        float[] fArr = gn0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(gn0Var.k);
                return;
            }
            RectF rectF = gn0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, gn0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        gn0 gn0Var = this.W;
        int i = gn0Var.d;
        rect.set(i, i, i, i);
        return gn0Var.e;
    }

    @Override
    public final void h() {
        fn0 fn0Var = this.m0;
        if (fn0Var != null) {
            fn0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        ife p = p();
        fn0 fn0Var = this.m0;
        if (p == fn0Var && fn0Var != null) {
            return true;
        }
        return false;
    }

    public final ife k(t95 t95Var) {
        t95 w = w(t95Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof y95)) {
            if (w instanceof x95) {
                cn0 cn0Var = this.k0;
                if (cn0Var == null) {
                    cn0 cn0Var2 = new cn0(this);
                    this.k0 = cn0Var2;
                    return cn0Var2;
                }
                return cn0Var;
            }
            dn0 dn0Var = this.l0;
            if (dn0Var == null) {
                dn0 dn0Var2 = new dn0(this);
                this.l0 = dn0Var2;
                return dn0Var2;
            }
            return dn0Var;
        }
        return this.j0;
    }

    public final Path m() {
        return this.W.k;
    }

    public final o95 n() {
        o95 o95Var;
        o95 o95Var2 = this.T;
        if (o95Var2 != null) {
            return o95Var2;
        }
        o95 o95Var3 = this.U;
        if (o95Var3 == null) {
            boolean z = this.V;
            gn0 gn0Var = this.W;
            if (z) {
                float f = gn0Var.i;
                int i = this.H;
                o95Var = new o95(0.0f, 0, 0.0f, 0, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f, (f + gn0Var.j) / 2.0f, lq2.f(0.5f, i, this.I));
            } else {
                o95Var = new o95(gn0Var.i, this.H, gn0Var.j, this.I, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.U = o95Var;
            return o95Var;
        }
        return o95Var3;
    }

    public final void o() {
        fn0 fn0Var = this.m0;
        if (fn0Var != null) {
            fn0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        gn0 gn0Var = this.W;
        gn0Var.a.set(rect);
        gn0Var.a();
        o();
    }

    public final ife p() {
        boolean z;
        fn0 fn0Var;
        t95 t95Var;
        boolean z2 = true;
        if (this.g0) {
            s95 s95Var = this.b;
            if (!s95Var.a) {
                t95Var = this.n;
            } else if (this.d0 && s95Var.b && Build.VERSION.SDK_INT >= 33) {
                t95Var = this.f;
            } else {
                t95Var = this.h;
            }
            if (this.r != t95Var) {
                this.r = t95Var;
                fn0 fn0Var2 = this.m0;
                if (fn0Var2 != null) {
                    fn0Var2.h = true;
                }
            }
        }
        t95 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        ife ifeVar = this.f0;
        if (ifeVar != null && !this.g0 && this.h0 == w && this.i0 == z) {
            return ifeVar;
        }
        this.g0 = false;
        this.h0 = w;
        this.i0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof in0) && !(w instanceof y95) && !(w instanceof x95)) {
            fn0 fn0Var3 = this.m0;
            fn0Var = fn0Var3;
            if (fn0Var3 == null) {
                fn0 fn0Var4 = new fn0(this);
                fn0Var4.g(this.s);
                fn0Var4.f(this.c / 255.0f);
                fn0Var4.d();
                this.m0 = fn0Var4;
                fn0Var = fn0Var4;
            }
        } else {
            fn0Var = k(w);
        }
        fn0 fn0Var5 = this.m0;
        if (fn0Var5 != null) {
            if (fn0Var != fn0Var5 || !this.d0 || !this.b.b || i < 33) {
                z2 = false;
            }
            fn0Var5.h(z2);
        }
        ife ifeVar2 = this.f0;
        if (ifeVar2 != fn0Var && ifeVar2 != null) {
            ifeVar2.a();
        }
        this.f0 = fn0Var;
        return fn0Var;
    }

    public final void q(zm0 zm0Var) {
        this.w = zm0Var;
        if (this.M < 0.0f) {
            this.M = this.Z;
            this.N = this.a0;
            this.O = this.b0;
        }
        updateColors();
        if (zm0Var instanceof kn0) {
            kn0 kn0Var = (kn0) zm0Var;
            float s0 = kn0Var.s0();
            float b0 = kn0Var.b0();
            gn0 gn0Var = this.W;
            gn0Var.i = s0;
            gn0Var.j = b0;
            this.U = null;
            float d1 = kn0Var.d1();
            float n02 = kn0Var.n0();
            float C0 = kn0Var.C0();
            this.Z = d1;
            this.a0 = n02;
            this.b0 = C0;
        }
    }

    public final void r(int i) {
        gn0 gn0Var = this.W;
        if (gn0Var.d != i) {
            gn0Var.d = i;
            gn0Var.a();
            o();
        }
    }

    public final void s(float f) {
        gn0 gn0Var = this.W;
        Arrays.fill(gn0Var.b, f);
        Arrays.fill(gn0Var.c, f);
        gn0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        gn0 gn0Var = this.W;
        float[] fArr = gn0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        gn0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        gn0 gn0Var = this.W;
        float[] fArr = gn0Var.b;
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
        float[] fArr2 = gn0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        gn0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.R = m7c.b;
        zm0 zm0Var = this.w;
        if (zm0Var != null) {
            if (zm0Var instanceof an0) {
                ((an0) zm0Var).d();
            }
            this.y = this.w.j();
            this.x = this.w.C1();
            this.H = this.w.O();
            this.I = this.w.G0();
            this.J = this.w.o1();
            this.K = this.w.z0();
            this.L = this.w.n1();
            zm0 zm0Var2 = this.w;
            if (zm0Var2 instanceof kn0) {
                kn0 kn0Var = (kn0) zm0Var2;
                float d1 = kn0Var.d1();
                float n02 = kn0Var.n0();
                float C0 = kn0Var.C0();
                this.Z = d1;
                this.a0 = n02;
                this.b0 = C0;
            } else if (zm0Var2.K0() >= 0.0f) {
                float K0 = this.w.K0();
                float J0 = this.w.J0();
                this.Z = K0;
                this.a0 = 0.0f;
                this.b0 = J0;
            } else {
                float f = this.M;
                if (f >= 0.0f) {
                    float f2 = this.N;
                    float f3 = this.O;
                    this.Z = f;
                    this.a0 = f2;
                    this.b0 = f3;
                }
            }
            this.U = null;
            fn0 fn0Var = this.m0;
            if (fn0Var != null) {
                fn0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.W.f = i;
        o();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
