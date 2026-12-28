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
public class in0 extends s55 implements tie {
    private static Path l0 = new Path();
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public float N;
    public int O;
    public int P;
    public p65 S;
    public p65 T;
    public boolean U;
    public final hn0 V;
    public cn0 W;
    public boolean X;
    public float Y;
    public float Z;
    public float a0;
    public boolean b0;
    public int c0;
    public fsg d0;
    public boolean e0;
    public final u65 f;
    public u65 f0;
    public boolean g0;
    public final u65 h;
    public final fn0 h0;
    public dn0 i0;
    public en0 j0;
    public gn0 k0;
    public final u65 n;
    public u65 r;
    public an0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float M = -1.0f;
    public int Q = cke.b;
    public final s65 R = new s65();

    public in0(u65 u65Var, u65 u65Var2, u65 u65Var3) {
        hn0 hn0Var = new hn0();
        this.V = hn0Var;
        this.a0 = 1.0f;
        this.c0 = c65.I;
        this.e0 = true;
        this.h0 = new fn0(this);
        this.f = u65Var;
        this.h = u65Var2;
        this.n = u65Var3;
        t65 t65Var = this.b;
        if (!t65Var.a) {
            u65Var = u65Var3;
        } else if (!this.b0 || !t65Var.b || Build.VERSION.SDK_INT < 33) {
            u65Var = u65Var2;
        }
        this.r = u65Var;
        hn0Var.i = nm.O(1.0f);
        hn0Var.j = nm.O(0.6666667f);
        this.Y = nm.O(1.0f);
        this.Z = nm.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (xvh.a(fArr)) {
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

    public static u65 w(u65 u65Var) {
        while (u65Var instanceof e75) {
            u65Var = ((e75) u65Var).a;
        }
        return u65Var;
    }

    @Override
    public final void a() {
        fsg p = p();
        gn0 gn0Var = this.k0;
        if (p == gn0Var && gn0Var != null) {
            gn0Var.e();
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
        u65 u65Var;
        int i = cke.b;
        if (this.Q != i) {
            this.Q = i;
            try {
                updateColors();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        int i2 = c65.I;
        if (this.c0 != i2) {
            this.c0 = i2;
            t65 f = c65.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        hn0 hn0Var = this.V;
        if (!hn0Var.m.isEmpty()) {
            fsg p = p();
            u65 u65Var2 = this.r;
            if (p == this.k0 && !canvas.isHardwareAccelerated()) {
                u65 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof d75) && (u65Var = ((d75) w).a) != null) {
                    w = w(u65Var);
                }
                u65Var2 = w;
                p = k(u65Var2);
            }
            p.b(canvas, u65Var2);
            float f2 = this.c / 255.0f;
            Rect rect = hn0Var.m;
            boolean e2 = hn0Var.e();
            s65 s65Var = this.R;
            if (e2) {
                Path path = hn0Var.k;
                long j = hn0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                p65 n = n();
                s65Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        s65Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            s65Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            s65Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            s65Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            s65Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, hn0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        fsg p = p();
        gn0 gn0Var = this.k0;
        if (p == gn0Var && gn0Var != null && !gn0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        gn0 gn0Var = this.k0;
        if (gn0Var != null) {
            gn0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(t65 t65Var) {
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
        hn0 hn0Var = this.V;
        boolean e = hn0Var.e();
        float[] fArr = hn0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(hn0Var.k);
                return;
            }
            RectF rectF = hn0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, hn0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        hn0 hn0Var = this.V;
        int i = hn0Var.d;
        rect.set(i, i, i, i);
        return hn0Var.e;
    }

    @Override
    public final void h() {
        gn0 gn0Var = this.k0;
        if (gn0Var != null) {
            gn0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        fsg p = p();
        gn0 gn0Var = this.k0;
        if (p == gn0Var && gn0Var != null) {
            return true;
        }
        return false;
    }

    public final fsg k(u65 u65Var) {
        u65 w = w(u65Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof z65)) {
            if (w instanceof y65) {
                dn0 dn0Var = this.i0;
                if (dn0Var == null) {
                    dn0 dn0Var2 = new dn0(this);
                    this.i0 = dn0Var2;
                    return dn0Var2;
                }
                return dn0Var;
            }
            en0 en0Var = this.j0;
            if (en0Var == null) {
                en0 en0Var2 = new en0(this);
                this.j0 = en0Var2;
                return en0Var2;
            }
            return en0Var;
        }
        return this.h0;
    }

    public final Path m() {
        return this.V.k;
    }

    public final p65 n() {
        p65 p65Var;
        p65 p65Var2 = this.S;
        if (p65Var2 != null) {
            return p65Var2;
        }
        p65 p65Var3 = this.T;
        if (p65Var3 == null) {
            boolean z = this.U;
            hn0 hn0Var = this.V;
            if (z) {
                float f = hn0Var.i;
                int i = this.H;
                p65Var = new p65(0.0f, 0, 0.0f, 0, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f, (f + hn0Var.j) / 2.0f, ro2.f(0.5f, i, this.I));
            } else {
                p65Var = new p65(hn0Var.i, this.H, hn0Var.j, this.I, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.T = p65Var;
            return p65Var;
        }
        return p65Var3;
    }

    public final void o() {
        gn0 gn0Var = this.k0;
        if (gn0Var != null) {
            gn0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        hn0 hn0Var = this.V;
        hn0Var.a.set(rect);
        hn0Var.a();
        o();
    }

    public final fsg p() {
        boolean z;
        gn0 gn0Var;
        u65 u65Var;
        boolean z2 = true;
        if (this.e0) {
            t65 t65Var = this.b;
            if (!t65Var.a) {
                u65Var = this.n;
            } else if (this.b0 && t65Var.b && Build.VERSION.SDK_INT >= 33) {
                u65Var = this.f;
            } else {
                u65Var = this.h;
            }
            if (this.r != u65Var) {
                this.r = u65Var;
                gn0 gn0Var2 = this.k0;
                if (gn0Var2 != null) {
                    gn0Var2.h = true;
                }
            }
        }
        u65 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        fsg fsgVar = this.d0;
        if (fsgVar != null && !this.e0 && this.f0 == w && this.g0 == z) {
            return fsgVar;
        }
        this.e0 = false;
        this.f0 = w;
        this.g0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof jn0) && !(w instanceof z65) && !(w instanceof y65)) {
            gn0 gn0Var3 = this.k0;
            gn0Var = gn0Var3;
            if (gn0Var3 == null) {
                gn0 gn0Var4 = new gn0(this);
                gn0Var4.g(this.s);
                gn0Var4.f(this.c / 255.0f);
                gn0Var4.d();
                this.k0 = gn0Var4;
                gn0Var = gn0Var4;
            }
        } else {
            gn0Var = k(w);
        }
        gn0 gn0Var5 = this.k0;
        if (gn0Var5 != null) {
            if (gn0Var != gn0Var5 || !this.b0 || !this.b.b || i < 33) {
                z2 = false;
            }
            gn0Var5.h(z2);
        }
        fsg fsgVar2 = this.d0;
        if (fsgVar2 != gn0Var && fsgVar2 != null) {
            fsgVar2.a();
        }
        this.d0 = gn0Var;
        return gn0Var;
    }

    public final void q(an0 an0Var) {
        this.w = an0Var;
        if (this.M < 0.0f) {
            this.M = this.Y;
            this.N = this.Z;
        }
        updateColors();
        if (an0Var instanceof nn0) {
            nn0 nn0Var = (nn0) an0Var;
            float f = nn0Var.f;
            float f2 = nn0Var.h;
            hn0 hn0Var = this.V;
            hn0Var.i = f;
            hn0Var.j = f2;
            this.T = null;
            float c = nn0Var.c();
            float b = nn0Var.b();
            this.Y = c;
            this.Z = b;
        }
    }

    public final void r(int i) {
        hn0 hn0Var = this.V;
        if (hn0Var.d != i) {
            hn0Var.d = i;
            hn0Var.a();
            o();
        }
    }

    public final void s(float f) {
        hn0 hn0Var = this.V;
        Arrays.fill(hn0Var.b, f);
        Arrays.fill(hn0Var.c, f);
        hn0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        hn0 hn0Var = this.V;
        float[] fArr = hn0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        hn0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        hn0 hn0Var = this.V;
        float[] fArr = hn0Var.b;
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
        float[] fArr2 = hn0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        hn0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.Q = cke.b;
        an0 an0Var = this.w;
        if (an0Var != null) {
            if (an0Var instanceof bn0) {
                ((bn0) an0Var).d();
            }
            this.y = this.w.l();
            this.x = this.w.M1();
            this.H = this.w.l0();
            this.I = this.w.O0();
            this.J = this.w.v1();
            this.K = this.w.D0();
            this.L = this.w.u1();
            an0 an0Var2 = this.w;
            if (an0Var2 instanceof nn0) {
                nn0 nn0Var = (nn0) an0Var2;
                float c = nn0Var.c();
                float b = nn0Var.b();
                this.Y = c;
                this.Z = b;
            } else if (an0Var2.R0() >= 0.0f) {
                float R0 = this.w.R0();
                float Q0 = this.w.Q0();
                this.Y = R0;
                this.Z = Q0;
            } else {
                float f = this.M;
                if (f >= 0.0f) {
                    float f2 = this.N;
                    this.Y = f;
                    this.Z = f2;
                }
            }
            this.T = null;
            gn0 gn0Var = this.k0;
            if (gn0Var != null) {
                gn0Var.h = true;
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
