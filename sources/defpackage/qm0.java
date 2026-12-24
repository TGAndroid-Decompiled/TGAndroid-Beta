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
public class qm0 extends n45 implements h0c {
    private static Path i0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public int L;
    public int M;
    public k55 P;
    public k55 Q;
    public boolean R;
    public final pm0 S;
    public km0 T;
    public boolean U;
    public float V;
    public float W;
    public float X;
    public boolean Y;
    public int Z;
    public r7e a0;
    public boolean b0;
    public p55 c0;
    public boolean d0;
    public final nm0 e0;
    public final p55 f;
    public lm0 f0;
    public mm0 g0;
    public final p55 h;
    public om0 h0;
    public final p55 n;
    public p55 r;
    public im0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int N = r1c.b;
    public final n55 O = new n55();

    public qm0(p55 p55Var, p55 p55Var2, p55 p55Var3) {
        pm0 pm0Var = new pm0();
        this.S = pm0Var;
        this.X = 1.0f;
        this.Z = x45.I;
        this.b0 = true;
        this.e0 = new nm0(this);
        this.f = p55Var;
        this.h = p55Var2;
        this.n = p55Var3;
        o55 o55Var = this.b;
        if (!o55Var.a) {
            p55Var = p55Var3;
        } else if (!this.Y || !o55Var.b || Build.VERSION.SDK_INT < 33) {
            p55Var = p55Var2;
        }
        this.r = p55Var;
        pm0Var.i = bm.O(1.0f);
        pm0Var.j = bm.O(0.6666667f);
        this.V = bm.O(1.0f);
        this.W = bm.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (sbf.a(fArr)) {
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

    public static p55 w(p55 p55Var) {
        while (p55Var instanceof z55) {
            p55Var = ((z55) p55Var).a;
        }
        return p55Var;
    }

    @Override
    public final void a() {
        r7e p = p();
        om0 om0Var = this.h0;
        if (p == om0Var && om0Var != null) {
            om0Var.e();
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
        p55 p55Var;
        int i = r1c.b;
        if (this.N != i) {
            this.N = i;
            try {
                updateColors();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        int i2 = x45.I;
        if (this.Z != i2) {
            this.Z = i2;
            o55 f = x45.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        pm0 pm0Var = this.S;
        if (!pm0Var.m.isEmpty()) {
            r7e p = p();
            p55 p55Var2 = this.r;
            if (p == this.h0 && !canvas.isHardwareAccelerated()) {
                p55 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof y55) && (p55Var = ((y55) w).a) != null) {
                    w = w(p55Var);
                }
                p55Var2 = w;
                p = k(p55Var2);
            }
            p.b(canvas, p55Var2);
            float f2 = this.c / 255.0f;
            Rect rect = pm0Var.m;
            boolean e2 = pm0Var.e();
            n55 n55Var = this.O;
            if (e2) {
                Path path = pm0Var.k;
                long j = pm0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                k55 n = n();
                n55Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        n55Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            n55Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            n55Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            n55Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            n55Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, pm0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        r7e p = p();
        om0 om0Var = this.h0;
        if (p == om0Var && om0Var != null && !om0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        om0 om0Var = this.h0;
        if (om0Var != null) {
            om0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(o55 o55Var) {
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
        pm0 pm0Var = this.S;
        boolean e = pm0Var.e();
        float[] fArr = pm0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(pm0Var.k);
                return;
            }
            RectF rectF = pm0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, pm0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        pm0 pm0Var = this.S;
        int i = pm0Var.d;
        rect.set(i, i, i, i);
        return pm0Var.e;
    }

    @Override
    public final void h() {
        om0 om0Var = this.h0;
        if (om0Var != null) {
            om0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        r7e p = p();
        om0 om0Var = this.h0;
        if (p == om0Var && om0Var != null) {
            return true;
        }
        return false;
    }

    public final r7e k(p55 p55Var) {
        p55 w = w(p55Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof u55)) {
            if (w instanceof t55) {
                lm0 lm0Var = this.f0;
                if (lm0Var == null) {
                    lm0 lm0Var2 = new lm0(this);
                    this.f0 = lm0Var2;
                    return lm0Var2;
                }
                return lm0Var;
            }
            mm0 mm0Var = this.g0;
            if (mm0Var == null) {
                mm0 mm0Var2 = new mm0(this);
                this.g0 = mm0Var2;
                return mm0Var2;
            }
            return mm0Var;
        }
        return this.e0;
    }

    public final Path m() {
        return this.S.k;
    }

    public final k55 n() {
        k55 k55Var;
        k55 k55Var2 = this.P;
        if (k55Var2 != null) {
            return k55Var2;
        }
        k55 k55Var3 = this.Q;
        if (k55Var3 == null) {
            boolean z = this.R;
            pm0 pm0Var = this.S;
            if (z) {
                float f = pm0Var.i;
                int i = this.E;
                k55Var = new k55(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + pm0Var.j) / 2.0f, fp2.f(0.5f, i, this.F));
            } else {
                k55Var = new k55(pm0Var.i, this.E, pm0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.Q = k55Var;
            return k55Var;
        }
        return k55Var3;
    }

    public final void o() {
        om0 om0Var = this.h0;
        if (om0Var != null) {
            om0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        pm0 pm0Var = this.S;
        pm0Var.a.set(rect);
        pm0Var.a();
        o();
    }

    public final r7e p() {
        boolean z;
        om0 om0Var;
        p55 p55Var;
        boolean z2 = true;
        if (this.b0) {
            o55 o55Var = this.b;
            if (!o55Var.a) {
                p55Var = this.n;
            } else if (this.Y && o55Var.b && Build.VERSION.SDK_INT >= 33) {
                p55Var = this.f;
            } else {
                p55Var = this.h;
            }
            if (this.r != p55Var) {
                this.r = p55Var;
                om0 om0Var2 = this.h0;
                if (om0Var2 != null) {
                    om0Var2.h = true;
                }
            }
        }
        p55 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        r7e r7eVar = this.a0;
        if (r7eVar != null && !this.b0 && this.c0 == w && this.d0 == z) {
            return r7eVar;
        }
        this.b0 = false;
        this.c0 = w;
        this.d0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof rm0) && !(w instanceof u55) && !(w instanceof t55)) {
            om0 om0Var3 = this.h0;
            om0Var = om0Var3;
            if (om0Var3 == null) {
                om0 om0Var4 = new om0(this);
                om0Var4.g(this.s);
                om0Var4.f(this.c / 255.0f);
                om0Var4.d();
                this.h0 = om0Var4;
                om0Var = om0Var4;
            }
        } else {
            om0Var = k(w);
        }
        om0 om0Var5 = this.h0;
        if (om0Var5 != null) {
            if (om0Var != om0Var5 || !this.Y || !this.b.b || i < 33) {
                z2 = false;
            }
            om0Var5.h(z2);
        }
        r7e r7eVar2 = this.a0;
        if (r7eVar2 != om0Var && r7eVar2 != null) {
            r7eVar2.a();
        }
        this.a0 = om0Var;
        return om0Var;
    }

    public final void q(im0 im0Var) {
        this.w = im0Var;
        if (this.J < 0.0f) {
            this.J = this.V;
            this.K = this.W;
        }
        updateColors();
        if (im0Var instanceof vm0) {
            vm0 vm0Var = (vm0) im0Var;
            float f = vm0Var.f;
            float f2 = vm0Var.h;
            pm0 pm0Var = this.S;
            pm0Var.i = f;
            pm0Var.j = f2;
            this.Q = null;
            float c = vm0Var.c();
            float b = vm0Var.b();
            this.V = c;
            this.W = b;
        }
    }

    public final void r(int i) {
        pm0 pm0Var = this.S;
        if (pm0Var.d != i) {
            pm0Var.d = i;
            pm0Var.a();
            o();
        }
    }

    public final void s(float f) {
        pm0 pm0Var = this.S;
        Arrays.fill(pm0Var.b, f);
        Arrays.fill(pm0Var.c, f);
        pm0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        pm0 pm0Var = this.S;
        float[] fArr = pm0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        pm0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        pm0 pm0Var = this.S;
        float[] fArr = pm0Var.b;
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
        float[] fArr2 = pm0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        pm0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.N = r1c.b;
        im0 im0Var = this.w;
        if (im0Var != null) {
            if (im0Var instanceof jm0) {
                ((jm0) im0Var).d();
            }
            this.y = this.w.j();
            this.x = this.w.P1();
            this.E = this.w.r0();
            this.F = this.w.P0();
            this.G = this.w.y1();
            this.H = this.w.H0();
            this.I = this.w.x1();
            im0 im0Var2 = this.w;
            if (im0Var2 instanceof vm0) {
                vm0 vm0Var = (vm0) im0Var2;
                float c = vm0Var.c();
                float b = vm0Var.b();
                this.V = c;
                this.W = b;
            } else if (im0Var2.T0() >= 0.0f) {
                float T0 = this.w.T0();
                float S0 = this.w.S0();
                this.V = T0;
                this.W = S0;
            } else {
                float f = this.J;
                if (f >= 0.0f) {
                    float f2 = this.K;
                    this.V = f;
                    this.W = f2;
                }
            }
            this.Q = null;
            om0 om0Var = this.h0;
            if (om0Var != null) {
                om0Var.h = true;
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
