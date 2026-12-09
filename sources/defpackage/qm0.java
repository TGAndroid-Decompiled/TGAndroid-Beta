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
public class qm0 extends n35 implements fwb {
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
    public l45 Q;
    public l45 R;
    public boolean S;
    public final pm0 T;
    public km0 U;
    public boolean V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public boolean a0;
    public int b0;
    public s2e c0;
    public boolean d0;
    public q45 e0;
    public final q45 f;
    public boolean f0;
    public final nm0 g0;
    public final q45 h;
    public lm0 h0;
    public mm0 i0;
    public om0 j0;
    public final q45 n;
    public q45 r;
    public im0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int O = lxb.b;
    public final o45 P = new o45();

    public qm0(q45 q45Var, q45 q45Var2, q45 q45Var3) {
        pm0 pm0Var = new pm0();
        this.T = pm0Var;
        this.Z = 1.0f;
        this.b0 = y35.I;
        this.d0 = true;
        this.g0 = new nm0(this);
        this.f = q45Var;
        this.h = q45Var2;
        this.n = q45Var3;
        p45 p45Var = this.b;
        if (!p45Var.a) {
            q45Var = q45Var3;
        } else if (!this.a0 || !p45Var.b || Build.VERSION.SDK_INT < 33) {
            q45Var = q45Var2;
        }
        this.r = q45Var;
        pm0Var.i = bm.O(1.0f);
        pm0Var.j = bm.O(0.6666667f);
        this.W = bm.O(1.0f);
        this.X = 0.0f;
        this.Y = bm.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (n6f.a(fArr)) {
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

    public static q45 w(q45 q45Var) {
        while (q45Var instanceof w45) {
            q45Var = ((w45) q45Var).a;
        }
        return q45Var;
    }

    @Override
    public final void a() {
        s2e p = p();
        om0 om0Var = this.j0;
        if (p == om0Var && om0Var != null) {
            om0Var.e();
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
        q45 q45Var;
        int i = lxb.b;
        if (this.O != i) {
            this.O = i;
            try {
                updateColors();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        int i2 = y35.I;
        if (this.b0 != i2) {
            this.b0 = i2;
            p45 f = y35.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        pm0 pm0Var = this.T;
        if (!pm0Var.m.isEmpty()) {
            s2e p = p();
            q45 q45Var2 = this.r;
            if (p == this.j0 && !canvas.isHardwareAccelerated()) {
                q45 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof v45) && (q45Var = ((v45) w).a) != null) {
                    w = w(q45Var);
                }
                q45Var2 = w;
                p = k(q45Var2);
            }
            p.b(canvas, q45Var2);
            float f2 = this.c / 255.0f;
            Rect rect = pm0Var.m;
            boolean e2 = pm0Var.e();
            o45 o45Var = this.P;
            if (e2) {
                Path path = pm0Var.k;
                long j = pm0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                l45 n = n();
                o45Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        o45Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            o45Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            o45Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            o45Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            o45Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, pm0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        s2e p = p();
        om0 om0Var = this.j0;
        if (p == om0Var && om0Var != null && !om0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        om0 om0Var = this.j0;
        if (om0Var != null) {
            om0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(p45 p45Var) {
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
        pm0 pm0Var = this.T;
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
        pm0 pm0Var = this.T;
        int i = pm0Var.d;
        rect.set(i, i, i, i);
        return pm0Var.e;
    }

    @Override
    public final void h() {
        om0 om0Var = this.j0;
        if (om0Var != null) {
            om0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        s2e p = p();
        om0 om0Var = this.j0;
        if (p == om0Var && om0Var != null) {
            return true;
        }
        return false;
    }

    public final s2e k(q45 q45Var) {
        q45 w = w(q45Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof s45)) {
            if (w instanceof r45) {
                lm0 lm0Var = this.h0;
                if (lm0Var == null) {
                    lm0 lm0Var2 = new lm0(this);
                    this.h0 = lm0Var2;
                    return lm0Var2;
                }
                return lm0Var;
            }
            mm0 mm0Var = this.i0;
            if (mm0Var == null) {
                mm0 mm0Var2 = new mm0(this);
                this.i0 = mm0Var2;
                return mm0Var2;
            }
            return mm0Var;
        }
        return this.g0;
    }

    public final Path m() {
        return this.T.k;
    }

    public final l45 n() {
        l45 l45Var;
        l45 l45Var2 = this.Q;
        if (l45Var2 != null) {
            return l45Var2;
        }
        l45 l45Var3 = this.R;
        if (l45Var3 == null) {
            boolean z = this.S;
            pm0 pm0Var = this.T;
            if (z) {
                float f = pm0Var.i;
                int i = this.E;
                l45Var = new l45(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + pm0Var.j) / 2.0f, vo2.f(0.5f, i, this.F));
            } else {
                l45Var = new l45(pm0Var.i, this.E, pm0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.R = l45Var;
            return l45Var;
        }
        return l45Var3;
    }

    public final void o() {
        om0 om0Var = this.j0;
        if (om0Var != null) {
            om0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        pm0 pm0Var = this.T;
        pm0Var.a.set(rect);
        pm0Var.a();
        o();
    }

    public final s2e p() {
        boolean z;
        om0 om0Var;
        q45 q45Var;
        boolean z2 = true;
        if (this.d0) {
            p45 p45Var = this.b;
            if (!p45Var.a) {
                q45Var = this.n;
            } else if (this.a0 && p45Var.b && Build.VERSION.SDK_INT >= 33) {
                q45Var = this.f;
            } else {
                q45Var = this.h;
            }
            if (this.r != q45Var) {
                this.r = q45Var;
                om0 om0Var2 = this.j0;
                if (om0Var2 != null) {
                    om0Var2.h = true;
                }
            }
        }
        q45 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        s2e s2eVar = this.c0;
        if (s2eVar != null && !this.d0 && this.e0 == w && this.f0 == z) {
            return s2eVar;
        }
        this.d0 = false;
        this.e0 = w;
        this.f0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof rm0) && !(w instanceof s45) && !(w instanceof r45)) {
            om0 om0Var3 = this.j0;
            om0Var = om0Var3;
            if (om0Var3 == null) {
                om0 om0Var4 = new om0(this);
                om0Var4.g(this.s);
                om0Var4.f(this.c / 255.0f);
                om0Var4.d();
                this.j0 = om0Var4;
                om0Var = om0Var4;
            }
        } else {
            om0Var = k(w);
        }
        om0 om0Var5 = this.j0;
        if (om0Var5 != null) {
            if (om0Var != om0Var5 || !this.a0 || !this.b.b || i < 33) {
                z2 = false;
            }
            om0Var5.h(z2);
        }
        s2e s2eVar2 = this.c0;
        if (s2eVar2 != om0Var && s2eVar2 != null) {
            s2eVar2.a();
        }
        this.c0 = om0Var;
        return om0Var;
    }

    public final void q(im0 im0Var) {
        this.w = im0Var;
        if (this.J < 0.0f) {
            this.J = this.W;
            this.K = this.X;
            this.L = this.Y;
        }
        updateColors();
        if (im0Var instanceof tm0) {
            tm0 tm0Var = (tm0) im0Var;
            float f0 = tm0Var.f0();
            float W = tm0Var.W();
            pm0 pm0Var = this.T;
            pm0Var.i = f0;
            pm0Var.j = W;
            this.R = null;
            float h1 = tm0Var.h1();
            float b0 = tm0Var.b0();
            float t0 = tm0Var.t0();
            this.W = h1;
            this.X = b0;
            this.Y = t0;
        }
    }

    public final void r(int i) {
        pm0 pm0Var = this.T;
        if (pm0Var.d != i) {
            pm0Var.d = i;
            pm0Var.a();
            o();
        }
    }

    public final void s(float f) {
        pm0 pm0Var = this.T;
        Arrays.fill(pm0Var.b, f);
        Arrays.fill(pm0Var.c, f);
        pm0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        pm0 pm0Var = this.T;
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
        pm0 pm0Var = this.T;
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
        this.O = lxb.b;
        im0 im0Var = this.w;
        if (im0Var != null) {
            if (im0Var instanceof jm0) {
                ((jm0) im0Var).d();
            }
            this.y = this.w.Z1();
            this.x = this.w.E1();
            this.E = this.w.U();
            this.F = this.w.C0();
            this.G = this.w.r1();
            this.H = this.w.p0();
            this.I = this.w.q1();
            im0 im0Var2 = this.w;
            if (im0Var2 instanceof tm0) {
                tm0 tm0Var = (tm0) im0Var2;
                float h1 = tm0Var.h1();
                float b0 = tm0Var.b0();
                float t0 = tm0Var.t0();
                this.W = h1;
                this.X = b0;
                this.Y = t0;
            } else if (im0Var2.I0() >= 0.0f) {
                float I0 = this.w.I0();
                float G0 = this.w.G0();
                this.W = I0;
                this.X = 0.0f;
                this.Y = G0;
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
            om0 om0Var = this.j0;
            if (om0Var != null) {
                om0Var.h = true;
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
