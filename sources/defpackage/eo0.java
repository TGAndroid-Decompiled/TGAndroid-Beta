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
public class eo0 extends u95 implements hrd {
    private static Path l0 = new Path();
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public float N;
    public int O;
    public int P;
    public ra5 S;
    public ra5 T;
    public boolean U;
    public final do0 V;
    public yn0 W;
    public boolean X;
    public float Y;
    public float Z;
    public float a0;
    public boolean b0;
    public int c0;
    public l1g d0;
    public boolean e0;
    public final wa5 f;
    public wa5 f0;
    public boolean g0;
    public final wa5 h;
    public final bo0 h0;
    public zn0 i0;
    public ao0 j0;
    public co0 k0;
    public final wa5 n;
    public wa5 r;
    public wn0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float M = -1.0f;
    public int Q = qsd.b;
    public final ua5 R = new ua5();

    public eo0(wa5 wa5Var, wa5 wa5Var2, wa5 wa5Var3) {
        do0 do0Var = new do0();
        this.V = do0Var;
        this.a0 = 1.0f;
        this.c0 = ea5.I;
        this.e0 = true;
        this.h0 = new bo0(this);
        this.f = wa5Var;
        this.h = wa5Var2;
        this.n = wa5Var3;
        va5 va5Var = this.b;
        if (!va5Var.a) {
            wa5Var = wa5Var3;
        } else if (!this.b0 || !va5Var.b || Build.VERSION.SDK_INT < 33) {
            wa5Var = wa5Var2;
        }
        this.r = wa5Var;
        do0Var.i = an.O(1.0f);
        do0Var.j = an.O(0.6666667f);
        this.Y = an.O(1.0f);
        this.Z = an.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (g5h.a(fArr)) {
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

    public static wa5 w(wa5 wa5Var) {
        while (wa5Var instanceof gb5) {
            wa5Var = ((gb5) wa5Var).a;
        }
        return wa5Var;
    }

    @Override
    public final void a() {
        l1g p = p();
        co0 co0Var = this.k0;
        if (p == co0Var && co0Var != null) {
            co0Var.e();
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
        wa5 wa5Var;
        int i = qsd.b;
        if (this.Q != i) {
            this.Q = i;
            try {
                updateColors();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        int i2 = ea5.I;
        if (this.c0 != i2) {
            this.c0 = i2;
            va5 f = ea5.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        do0 do0Var = this.V;
        if (!do0Var.m.isEmpty()) {
            l1g p = p();
            wa5 wa5Var2 = this.r;
            if (p == this.k0 && !canvas.isHardwareAccelerated()) {
                wa5 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof fb5) && (wa5Var = ((fb5) w).a) != null) {
                    w = w(wa5Var);
                }
                wa5Var2 = w;
                p = k(wa5Var2);
            }
            p.b(canvas, wa5Var2);
            float f2 = this.c / 255.0f;
            Rect rect = do0Var.m;
            boolean e2 = do0Var.e();
            ua5 ua5Var = this.R;
            if (e2) {
                Path path = do0Var.k;
                long j = do0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                ra5 n = n();
                ua5Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        ua5Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            ua5Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            ua5Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            ua5Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            ua5Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, do0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        l1g p = p();
        co0 co0Var = this.k0;
        if (p == co0Var && co0Var != null && !co0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        co0 co0Var = this.k0;
        if (co0Var != null) {
            co0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(va5 va5Var) {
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
        do0 do0Var = this.V;
        boolean e = do0Var.e();
        float[] fArr = do0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(do0Var.k);
                return;
            }
            RectF rectF = do0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, do0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        do0 do0Var = this.V;
        int i = do0Var.d;
        rect.set(i, i, i, i);
        return do0Var.e;
    }

    @Override
    public final void h() {
        co0 co0Var = this.k0;
        if (co0Var != null) {
            co0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        l1g p = p();
        co0 co0Var = this.k0;
        if (p == co0Var && co0Var != null) {
            return true;
        }
        return false;
    }

    public final l1g k(wa5 wa5Var) {
        wa5 w = w(wa5Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof bb5)) {
            if (w instanceof ab5) {
                zn0 zn0Var = this.i0;
                if (zn0Var == null) {
                    zn0 zn0Var2 = new zn0(this);
                    this.i0 = zn0Var2;
                    return zn0Var2;
                }
                return zn0Var;
            }
            ao0 ao0Var = this.j0;
            if (ao0Var == null) {
                ao0 ao0Var2 = new ao0(this);
                this.j0 = ao0Var2;
                return ao0Var2;
            }
            return ao0Var;
        }
        return this.h0;
    }

    public final Path m() {
        return this.V.k;
    }

    public final ra5 n() {
        ra5 ra5Var;
        ra5 ra5Var2 = this.S;
        if (ra5Var2 != null) {
            return ra5Var2;
        }
        ra5 ra5Var3 = this.T;
        if (ra5Var3 == null) {
            boolean z = this.U;
            do0 do0Var = this.V;
            if (z) {
                float f = do0Var.i;
                int i = this.H;
                ra5Var = new ra5(0.0f, 0, 0.0f, 0, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f, (f + do0Var.j) / 2.0f, gr2.f(0.5f, i, this.I));
            } else {
                ra5Var = new ra5(do0Var.i, this.H, do0Var.j, this.I, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.T = ra5Var;
            return ra5Var;
        }
        return ra5Var3;
    }

    public final void o() {
        co0 co0Var = this.k0;
        if (co0Var != null) {
            co0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        do0 do0Var = this.V;
        do0Var.a.set(rect);
        do0Var.a();
        o();
    }

    public final l1g p() {
        boolean z;
        co0 co0Var;
        wa5 wa5Var;
        boolean z2 = true;
        if (this.e0) {
            va5 va5Var = this.b;
            if (!va5Var.a) {
                wa5Var = this.n;
            } else if (this.b0 && va5Var.b && Build.VERSION.SDK_INT >= 33) {
                wa5Var = this.f;
            } else {
                wa5Var = this.h;
            }
            if (this.r != wa5Var) {
                this.r = wa5Var;
                co0 co0Var2 = this.k0;
                if (co0Var2 != null) {
                    co0Var2.h = true;
                }
            }
        }
        wa5 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        l1g l1gVar = this.d0;
        if (l1gVar != null && !this.e0 && this.f0 == w && this.g0 == z) {
            return l1gVar;
        }
        this.e0 = false;
        this.f0 = w;
        this.g0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof fo0) && !(w instanceof bb5) && !(w instanceof ab5)) {
            co0 co0Var3 = this.k0;
            co0Var = co0Var3;
            if (co0Var3 == null) {
                co0 co0Var4 = new co0(this);
                co0Var4.g(this.s);
                co0Var4.f(this.c / 255.0f);
                co0Var4.d();
                this.k0 = co0Var4;
                co0Var = co0Var4;
            }
        } else {
            co0Var = k(w);
        }
        co0 co0Var5 = this.k0;
        if (co0Var5 != null) {
            if (co0Var != co0Var5 || !this.b0 || !this.b.b || i < 33) {
                z2 = false;
            }
            co0Var5.h(z2);
        }
        l1g l1gVar2 = this.d0;
        if (l1gVar2 != co0Var && l1gVar2 != null) {
            l1gVar2.a();
        }
        this.d0 = co0Var;
        return co0Var;
    }

    public final void q(wn0 wn0Var) {
        this.w = wn0Var;
        if (this.M < 0.0f) {
            this.M = this.Y;
            this.N = this.Z;
        }
        updateColors();
        if (wn0Var instanceof jo0) {
            jo0 jo0Var = (jo0) wn0Var;
            float f = jo0Var.f;
            float f2 = jo0Var.h;
            do0 do0Var = this.V;
            do0Var.i = f;
            do0Var.j = f2;
            this.T = null;
            float c = jo0Var.c();
            float b = jo0Var.b();
            this.Y = c;
            this.Z = b;
        }
    }

    public final void r(int i) {
        do0 do0Var = this.V;
        if (do0Var.d != i) {
            do0Var.d = i;
            do0Var.a();
            o();
        }
    }

    public final void s(float f) {
        do0 do0Var = this.V;
        Arrays.fill(do0Var.b, f);
        Arrays.fill(do0Var.c, f);
        do0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        do0 do0Var = this.V;
        float[] fArr = do0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        do0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        do0 do0Var = this.V;
        float[] fArr = do0Var.b;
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
        float[] fArr2 = do0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        do0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.Q = qsd.b;
        wn0 wn0Var = this.w;
        if (wn0Var != null) {
            if (wn0Var instanceof xn0) {
                ((xn0) wn0Var).d();
            }
            this.y = this.w.l();
            this.x = this.w.E1();
            this.H = this.w.m0();
            this.I = this.w.G0();
            this.J = this.w.p1();
            this.K = this.w.z0();
            this.L = this.w.o1();
            wn0 wn0Var2 = this.w;
            if (wn0Var2 instanceof jo0) {
                jo0 jo0Var = (jo0) wn0Var2;
                float c = jo0Var.c();
                float b = jo0Var.b();
                this.Y = c;
                this.Z = b;
            } else if (wn0Var2.K0() >= 0.0f) {
                float K0 = this.w.K0();
                float J0 = this.w.J0();
                this.Y = K0;
                this.Z = J0;
            } else {
                float f = this.M;
                if (f >= 0.0f) {
                    float f2 = this.N;
                    this.Y = f;
                    this.Z = f2;
                }
            }
            this.T = null;
            co0 co0Var = this.k0;
            if (co0Var != null) {
                co0Var.h = true;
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
