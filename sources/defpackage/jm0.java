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
public class jm0 extends d05 implements tqb {
    private static Path i0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public int L;
    public int M;
    public a15 P;
    public a15 Q;
    public boolean R;
    public final im0 S;
    public dm0 T;
    public boolean U;
    public float V;
    public float W;
    public float X;
    public boolean Y;
    public int Z;
    public owd a0;
    public boolean b0;
    public f15 c0;
    public boolean d0;
    public final gm0 e0;
    public final f15 f;
    public em0 f0;
    public fm0 g0;
    public final f15 h;
    public hm0 h0;
    public final f15 n;
    public f15 r;
    public bm0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int N = asb.b;
    public final d15 O = new d15();

    public jm0(f15 f15Var, f15 f15Var2, f15 f15Var3) {
        im0 im0Var = new im0();
        this.S = im0Var;
        this.X = 1.0f;
        this.Z = o05.G;
        this.b0 = true;
        this.e0 = new gm0(this);
        this.f = f15Var;
        this.h = f15Var2;
        this.n = f15Var3;
        e15 e15Var = this.b;
        if (!e15Var.a) {
            f15Var = f15Var3;
        } else if (!this.Y || !e15Var.b || Build.VERSION.SDK_INT < 33) {
            f15Var = f15Var2;
        }
        this.r = f15Var;
        im0Var.i = hm.N(1.0f);
        im0Var.j = hm.N(0.6666667f);
        this.V = hm.N(1.0f);
        this.W = hm.N(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (k0f.a(fArr)) {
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

    public static f15 w(f15 f15Var) {
        while (f15Var instanceof l15) {
            f15Var = ((l15) f15Var).a;
        }
        return f15Var;
    }

    @Override
    public final void a() {
        owd p = p();
        hm0 hm0Var = this.h0;
        if (p == hm0Var && hm0Var != null) {
            hm0Var.e();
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
        f15 f15Var;
        int i = asb.b;
        if (this.N != i) {
            this.N = i;
            try {
                updateColors();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        int i2 = o05.G;
        if (this.Z != i2) {
            this.Z = i2;
            e15 f = o05.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        im0 im0Var = this.S;
        if (!im0Var.m.isEmpty()) {
            owd p = p();
            f15 f15Var2 = this.r;
            if (p == this.h0 && !canvas.isHardwareAccelerated()) {
                f15 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof k15) && (f15Var = ((k15) w).a) != null) {
                    w = w(f15Var);
                }
                f15Var2 = w;
                p = k(f15Var2);
            }
            p.b(canvas, f15Var2);
            float f2 = this.c / 255.0f;
            Rect rect = im0Var.m;
            boolean e2 = im0Var.e();
            d15 d15Var = this.O;
            if (e2) {
                Path path = im0Var.k;
                long j = im0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                a15 n = n();
                d15Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        d15Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            d15Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            d15Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            d15Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            d15Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, im0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        owd p = p();
        hm0 hm0Var = this.h0;
        if (p == hm0Var && hm0Var != null && !hm0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        hm0 hm0Var = this.h0;
        if (hm0Var != null) {
            hm0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(e15 e15Var) {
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
        im0 im0Var = this.S;
        boolean e = im0Var.e();
        float[] fArr = im0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(im0Var.k);
                return;
            }
            RectF rectF = im0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, im0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        im0 im0Var = this.S;
        int i = im0Var.d;
        rect.set(i, i, i, i);
        return im0Var.e;
    }

    @Override
    public final void h() {
        hm0 hm0Var = this.h0;
        if (hm0Var != null) {
            hm0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        owd p = p();
        hm0 hm0Var = this.h0;
        if (p == hm0Var && hm0Var != null) {
            return true;
        }
        return false;
    }

    public final owd k(f15 f15Var) {
        f15 w = w(f15Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof h15)) {
            if (w instanceof g15) {
                em0 em0Var = this.f0;
                if (em0Var == null) {
                    em0 em0Var2 = new em0(this);
                    this.f0 = em0Var2;
                    return em0Var2;
                }
                return em0Var;
            }
            fm0 fm0Var = this.g0;
            if (fm0Var == null) {
                fm0 fm0Var2 = new fm0(this);
                this.g0 = fm0Var2;
                return fm0Var2;
            }
            return fm0Var;
        }
        return this.e0;
    }

    public final Path m() {
        return this.S.k;
    }

    public final a15 n() {
        a15 a15Var;
        a15 a15Var2 = this.P;
        if (a15Var2 != null) {
            return a15Var2;
        }
        a15 a15Var3 = this.Q;
        if (a15Var3 == null) {
            boolean z = this.R;
            im0 im0Var = this.S;
            if (z) {
                float f = im0Var.i;
                int i = this.E;
                a15Var = new a15(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + im0Var.j) / 2.0f, co2.f(0.5f, i, this.F));
            } else {
                a15Var = new a15(im0Var.i, this.E, im0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.Q = a15Var;
            return a15Var;
        }
        return a15Var3;
    }

    public final void o() {
        hm0 hm0Var = this.h0;
        if (hm0Var != null) {
            hm0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        im0 im0Var = this.S;
        im0Var.a.set(rect);
        im0Var.a();
        o();
    }

    public final owd p() {
        boolean z;
        hm0 hm0Var;
        f15 f15Var;
        boolean z2 = true;
        if (this.b0) {
            e15 e15Var = this.b;
            if (!e15Var.a) {
                f15Var = this.n;
            } else if (this.Y && e15Var.b && Build.VERSION.SDK_INT >= 33) {
                f15Var = this.f;
            } else {
                f15Var = this.h;
            }
            if (this.r != f15Var) {
                this.r = f15Var;
                hm0 hm0Var2 = this.h0;
                if (hm0Var2 != null) {
                    hm0Var2.h = true;
                }
            }
        }
        f15 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        owd owdVar = this.a0;
        if (owdVar != null && !this.b0 && this.c0 == w && this.d0 == z) {
            return owdVar;
        }
        this.b0 = false;
        this.c0 = w;
        this.d0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof km0) && !(w instanceof h15) && !(w instanceof g15)) {
            hm0 hm0Var3 = this.h0;
            hm0Var = hm0Var3;
            if (hm0Var3 == null) {
                hm0 hm0Var4 = new hm0(this);
                hm0Var4.g(this.s);
                hm0Var4.f(this.c / 255.0f);
                hm0Var4.d();
                this.h0 = hm0Var4;
                hm0Var = hm0Var4;
            }
        } else {
            hm0Var = k(w);
        }
        hm0 hm0Var5 = this.h0;
        if (hm0Var5 != null) {
            if (hm0Var != hm0Var5 || !this.Y || !this.b.b || i < 33) {
                z2 = false;
            }
            hm0Var5.h(z2);
        }
        owd owdVar2 = this.a0;
        if (owdVar2 != hm0Var && owdVar2 != null) {
            owdVar2.a();
        }
        this.a0 = hm0Var;
        return hm0Var;
    }

    public final void q(bm0 bm0Var) {
        this.w = bm0Var;
        if (this.J < 0.0f) {
            this.J = this.V;
            this.K = this.W;
        }
        updateColors();
        if (bm0Var instanceof om0) {
            om0 om0Var = (om0) bm0Var;
            float f = om0Var.f;
            float f2 = om0Var.h;
            im0 im0Var = this.S;
            im0Var.i = f;
            im0Var.j = f2;
            this.Q = null;
            float c = om0Var.c();
            float b = om0Var.b();
            this.V = c;
            this.W = b;
        }
    }

    public final void r(int i) {
        im0 im0Var = this.S;
        if (im0Var.d != i) {
            im0Var.d = i;
            im0Var.a();
            o();
        }
    }

    public final void s(float f) {
        im0 im0Var = this.S;
        Arrays.fill(im0Var.b, f);
        Arrays.fill(im0Var.c, f);
        im0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        im0 im0Var = this.S;
        float[] fArr = im0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        im0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        im0 im0Var = this.S;
        float[] fArr = im0Var.b;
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
        float[] fArr2 = im0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        im0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.N = asb.b;
        bm0 bm0Var = this.w;
        if (bm0Var != null) {
            if (bm0Var instanceof cm0) {
                ((cm0) bm0Var).d();
            }
            this.y = this.w.Q1();
            this.x = this.w.x1();
            this.E = this.w.X();
            this.F = this.w.x0();
            this.G = this.w.p1();
            this.H = this.w.p0();
            this.I = this.w.m1();
            bm0 bm0Var2 = this.w;
            if (bm0Var2 instanceof om0) {
                om0 om0Var = (om0) bm0Var2;
                float c = om0Var.c();
                float b = om0Var.b();
                this.V = c;
                this.W = b;
            } else if (bm0Var2.D0() >= 0.0f) {
                float D0 = this.w.D0();
                float B0 = this.w.B0();
                this.V = D0;
                this.W = B0;
            } else {
                float f = this.J;
                if (f >= 0.0f) {
                    float f2 = this.K;
                    this.V = f;
                    this.W = f2;
                }
            }
            this.Q = null;
            hm0 hm0Var = this.h0;
            if (hm0Var != null) {
                hm0Var.h = true;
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
