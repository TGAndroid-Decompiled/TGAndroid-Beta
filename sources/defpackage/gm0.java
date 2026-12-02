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
public class gm0 extends t15 implements ptb {
    private static Path i0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public int L;
    public int M;
    public r25 P;
    public r25 Q;
    public boolean R;
    public final fm0 S;
    public am0 T;
    public boolean U;
    public float V;
    public float W;
    public float X;
    public boolean Y;
    public int Z;
    public f0e a0;
    public boolean b0;
    public w25 c0;
    public boolean d0;
    public final dm0 e0;
    public final w25 f;
    public bm0 f0;
    public cm0 g0;
    public final w25 h;
    public em0 h0;
    public final w25 n;
    public w25 r;
    public yl0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int N = vub.b;
    public final u25 O = new u25();

    public gm0(w25 w25Var, w25 w25Var2, w25 w25Var3) {
        fm0 fm0Var = new fm0();
        this.S = fm0Var;
        this.X = 1.0f;
        this.Z = e25.I;
        this.b0 = true;
        this.e0 = new dm0(this);
        this.f = w25Var;
        this.h = w25Var2;
        this.n = w25Var3;
        v25 v25Var = this.b;
        if (!v25Var.a) {
            w25Var = w25Var3;
        } else if (!this.Y || !v25Var.b || Build.VERSION.SDK_INT < 33) {
            w25Var = w25Var2;
        }
        this.r = w25Var;
        fm0Var.i = ol.O(1.0f);
        fm0Var.j = ol.O(0.6666667f);
        this.V = ol.O(1.0f);
        this.W = ol.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (u3f.a(fArr)) {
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

    public static w25 w(w25 w25Var) {
        while (w25Var instanceof c35) {
            w25Var = ((c35) w25Var).a;
        }
        return w25Var;
    }

    @Override
    public final void a() {
        f0e p = p();
        em0 em0Var = this.h0;
        if (p == em0Var && em0Var != null) {
            em0Var.e();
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
        w25 w25Var;
        int i = vub.b;
        if (this.N != i) {
            this.N = i;
            try {
                updateColors();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        int i2 = e25.I;
        if (this.Z != i2) {
            this.Z = i2;
            v25 f = e25.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        fm0 fm0Var = this.S;
        if (!fm0Var.m.isEmpty()) {
            f0e p = p();
            w25 w25Var2 = this.r;
            if (p == this.h0 && !canvas.isHardwareAccelerated()) {
                w25 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof b35) && (w25Var = ((b35) w).a) != null) {
                    w = w(w25Var);
                }
                w25Var2 = w;
                p = k(w25Var2);
            }
            p.b(canvas, w25Var2);
            float f2 = this.c / 255.0f;
            Rect rect = fm0Var.m;
            boolean e2 = fm0Var.e();
            u25 u25Var = this.O;
            if (e2) {
                Path path = fm0Var.k;
                long j = fm0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                r25 n = n();
                u25Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        u25Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            u25Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            u25Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            u25Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            u25Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, fm0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        f0e p = p();
        em0 em0Var = this.h0;
        if (p == em0Var && em0Var != null && !em0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        em0 em0Var = this.h0;
        if (em0Var != null) {
            em0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(v25 v25Var) {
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
        fm0 fm0Var = this.S;
        boolean e = fm0Var.e();
        float[] fArr = fm0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(fm0Var.k);
                return;
            }
            RectF rectF = fm0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, fm0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        fm0 fm0Var = this.S;
        int i = fm0Var.d;
        rect.set(i, i, i, i);
        return fm0Var.e;
    }

    @Override
    public final void h() {
        em0 em0Var = this.h0;
        if (em0Var != null) {
            em0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        f0e p = p();
        em0 em0Var = this.h0;
        if (p == em0Var && em0Var != null) {
            return true;
        }
        return false;
    }

    public final f0e k(w25 w25Var) {
        w25 w = w(w25Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof y25)) {
            if (w instanceof x25) {
                bm0 bm0Var = this.f0;
                if (bm0Var == null) {
                    bm0 bm0Var2 = new bm0(this);
                    this.f0 = bm0Var2;
                    return bm0Var2;
                }
                return bm0Var;
            }
            cm0 cm0Var = this.g0;
            if (cm0Var == null) {
                cm0 cm0Var2 = new cm0(this);
                this.g0 = cm0Var2;
                return cm0Var2;
            }
            return cm0Var;
        }
        return this.e0;
    }

    public final Path m() {
        return this.S.k;
    }

    public final r25 n() {
        r25 r25Var;
        r25 r25Var2 = this.P;
        if (r25Var2 != null) {
            return r25Var2;
        }
        r25 r25Var3 = this.Q;
        if (r25Var3 == null) {
            boolean z = this.R;
            fm0 fm0Var = this.S;
            if (z) {
                float f = fm0Var.i;
                int i = this.E;
                r25Var = new r25(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + fm0Var.j) / 2.0f, lo2.f(0.5f, i, this.F));
            } else {
                r25Var = new r25(fm0Var.i, this.E, fm0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.Q = r25Var;
            return r25Var;
        }
        return r25Var3;
    }

    public final void o() {
        em0 em0Var = this.h0;
        if (em0Var != null) {
            em0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        fm0 fm0Var = this.S;
        fm0Var.a.set(rect);
        fm0Var.a();
        o();
    }

    public final f0e p() {
        boolean z;
        em0 em0Var;
        w25 w25Var;
        boolean z2 = true;
        if (this.b0) {
            v25 v25Var = this.b;
            if (!v25Var.a) {
                w25Var = this.n;
            } else if (this.Y && v25Var.b && Build.VERSION.SDK_INT >= 33) {
                w25Var = this.f;
            } else {
                w25Var = this.h;
            }
            if (this.r != w25Var) {
                this.r = w25Var;
                em0 em0Var2 = this.h0;
                if (em0Var2 != null) {
                    em0Var2.h = true;
                }
            }
        }
        w25 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        f0e f0eVar = this.a0;
        if (f0eVar != null && !this.b0 && this.c0 == w && this.d0 == z) {
            return f0eVar;
        }
        this.b0 = false;
        this.c0 = w;
        this.d0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof hm0) && !(w instanceof y25) && !(w instanceof x25)) {
            em0 em0Var3 = this.h0;
            em0Var = em0Var3;
            if (em0Var3 == null) {
                em0 em0Var4 = new em0(this);
                em0Var4.g(this.s);
                em0Var4.f(this.c / 255.0f);
                em0Var4.d();
                this.h0 = em0Var4;
                em0Var = em0Var4;
            }
        } else {
            em0Var = k(w);
        }
        em0 em0Var5 = this.h0;
        if (em0Var5 != null) {
            if (em0Var != em0Var5 || !this.Y || !this.b.b || i < 33) {
                z2 = false;
            }
            em0Var5.h(z2);
        }
        f0e f0eVar2 = this.a0;
        if (f0eVar2 != em0Var && f0eVar2 != null) {
            f0eVar2.a();
        }
        this.a0 = em0Var;
        return em0Var;
    }

    public final void q(yl0 yl0Var) {
        this.w = yl0Var;
        if (this.J < 0.0f) {
            this.J = this.V;
            this.K = this.W;
        }
        updateColors();
        if (yl0Var instanceof lm0) {
            lm0 lm0Var = (lm0) yl0Var;
            float f = lm0Var.f;
            float f2 = lm0Var.h;
            fm0 fm0Var = this.S;
            fm0Var.i = f;
            fm0Var.j = f2;
            this.Q = null;
            float c = lm0Var.c();
            float b = lm0Var.b();
            this.V = c;
            this.W = b;
        }
    }

    public final void r(int i) {
        fm0 fm0Var = this.S;
        if (fm0Var.d != i) {
            fm0Var.d = i;
            fm0Var.a();
            o();
        }
    }

    public final void s(float f) {
        fm0 fm0Var = this.S;
        Arrays.fill(fm0Var.b, f);
        Arrays.fill(fm0Var.c, f);
        fm0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        fm0 fm0Var = this.S;
        float[] fArr = fm0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        fm0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        fm0 fm0Var = this.S;
        float[] fArr = fm0Var.b;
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
        float[] fArr2 = fm0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        fm0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.N = vub.b;
        yl0 yl0Var = this.w;
        if (yl0Var != null) {
            if (yl0Var instanceof zl0) {
                ((zl0) yl0Var).d();
            }
            this.y = this.w.Q1();
            this.x = this.w.x1();
            this.E = this.w.V();
            this.F = this.w.v0();
            this.G = this.w.p1();
            this.H = this.w.m0();
            this.I = this.w.m1();
            yl0 yl0Var2 = this.w;
            if (yl0Var2 instanceof lm0) {
                lm0 lm0Var = (lm0) yl0Var2;
                float c = lm0Var.c();
                float b = lm0Var.b();
                this.V = c;
                this.W = b;
            } else if (yl0Var2.B0() >= 0.0f) {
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
            em0 em0Var = this.h0;
            if (em0Var != null) {
                em0Var.h = true;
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
