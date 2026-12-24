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
public class io0 extends aa5 implements e8c {
    private static Path l0 = new Path();
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public float N;
    public int O;
    public int P;
    public xa5 S;
    public xa5 T;
    public boolean U;
    public final ho0 V;
    public co0 W;
    public boolean X;
    public float Y;
    public float Z;
    public float a0;
    public boolean b0;
    public int c0;
    public yhe d0;
    public boolean e0;
    public final cb5 f;
    public cb5 f0;
    public boolean g0;
    public final cb5 h;
    public final fo0 h0;
    public do0 i0;
    public eo0 j0;
    public go0 k0;
    public final cb5 n;
    public cb5 r;
    public ao0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float M = -1.0f;
    public int Q = n9c.b;
    public final ab5 R = new ab5();

    public io0(cb5 cb5Var, cb5 cb5Var2, cb5 cb5Var3) {
        ho0 ho0Var = new ho0();
        this.V = ho0Var;
        this.a0 = 1.0f;
        this.c0 = ka5.I;
        this.e0 = true;
        this.h0 = new fo0(this);
        this.f = cb5Var;
        this.h = cb5Var2;
        this.n = cb5Var3;
        bb5 bb5Var = this.b;
        if (!bb5Var.a) {
            cb5Var = cb5Var3;
        } else if (!this.b0 || !bb5Var.b || Build.VERSION.SDK_INT < 33) {
            cb5Var = cb5Var2;
        }
        this.r = cb5Var;
        ho0Var.i = cn.O(1.0f);
        ho0Var.j = cn.O(0.6666667f);
        this.Y = cn.O(1.0f);
        this.Z = cn.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (ylf.a(fArr)) {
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

    public static cb5 w(cb5 cb5Var) {
        while (cb5Var instanceof mb5) {
            cb5Var = ((mb5) cb5Var).a;
        }
        return cb5Var;
    }

    @Override
    public final void a() {
        yhe p = p();
        go0 go0Var = this.k0;
        if (p == go0Var && go0Var != null) {
            go0Var.e();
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
        cb5 cb5Var;
        int i = n9c.b;
        if (this.Q != i) {
            this.Q = i;
            try {
                updateColors();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        int i2 = ka5.I;
        if (this.c0 != i2) {
            this.c0 = i2;
            bb5 f = ka5.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        ho0 ho0Var = this.V;
        if (!ho0Var.m.isEmpty()) {
            yhe p = p();
            cb5 cb5Var2 = this.r;
            if (p == this.k0 && !canvas.isHardwareAccelerated()) {
                cb5 w = w(w(this.r));
                if (Build.VERSION.SDK_INT >= 29 && (w instanceof lb5) && (cb5Var = ((lb5) w).a) != null) {
                    w = w(cb5Var);
                }
                cb5Var2 = w;
                p = k(cb5Var2);
            }
            p.b(canvas, cb5Var2);
            float f2 = this.c / 255.0f;
            Rect rect = ho0Var.m;
            boolean e2 = ho0Var.e();
            ab5 ab5Var = this.R;
            if (e2) {
                Path path = ho0Var.k;
                long j = ho0Var.x;
                float f3 = rect.left;
                float f4 = rect.top;
                float f5 = rect.right;
                float f6 = rect.bottom;
                xa5 n = n();
                ab5Var.getClass();
                float f7 = f6 - f4;
                if (f5 - f3 >= 1.0f && f7 >= 1.0f && f2 > 0.0f) {
                    if (n.a()) {
                        ab5Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
                    }
                    if (n.a > 0.05f) {
                        int i3 = n.b;
                        if ((i3 >>> 24) != 0) {
                            ab5Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
                        }
                    }
                    if (n.c > 0.05f) {
                        int i4 = n.d;
                        if ((i4 >>> 24) != 0) {
                            ab5Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
                        }
                    }
                    if (n.k > 0.05f) {
                        int i5 = n.l;
                        if ((i5 >>> 24) != 0) {
                            ab5Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            ab5Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, ho0Var.b, n(), f2);
        }
    }

    @Override
    public final boolean e() {
        yhe p = p();
        go0 go0Var = this.k0;
        if (p == go0Var && go0Var != null && !go0Var.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(int i) {
        go0 go0Var = this.k0;
        if (go0Var != null) {
            go0Var.f(i / 255.0f);
        }
    }

    @Override
    public final void g(bb5 bb5Var) {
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
        ho0 ho0Var = this.V;
        boolean e = ho0Var.e();
        float[] fArr = ho0Var.b;
        if (e) {
            if (Build.VERSION.SDK_INT >= 30) {
                outline.setPath(ho0Var.k);
                return;
            }
            RectF rectF = ho0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
            return;
        }
        l(outline, ho0Var.m, fArr);
    }

    @Override
    public final boolean getPadding(Rect rect) {
        ho0 ho0Var = this.V;
        int i = ho0Var.d;
        rect.set(i, i, i, i);
        return ho0Var.e;
    }

    @Override
    public final void h() {
        go0 go0Var = this.k0;
        if (go0Var != null) {
            go0Var.h = true;
        }
    }

    @Override
    public final boolean j() {
        yhe p = p();
        go0 go0Var = this.k0;
        if (p == go0Var && go0Var != null) {
            return true;
        }
        return false;
    }

    public final yhe k(cb5 cb5Var) {
        cb5 w = w(cb5Var);
        if (Color.alpha(this.y) != 255 && !(w instanceof hb5)) {
            if (w instanceof gb5) {
                do0 do0Var = this.i0;
                if (do0Var == null) {
                    do0 do0Var2 = new do0(this);
                    this.i0 = do0Var2;
                    return do0Var2;
                }
                return do0Var;
            }
            eo0 eo0Var = this.j0;
            if (eo0Var == null) {
                eo0 eo0Var2 = new eo0(this);
                this.j0 = eo0Var2;
                return eo0Var2;
            }
            return eo0Var;
        }
        return this.h0;
    }

    public final Path m() {
        return this.V.k;
    }

    public final xa5 n() {
        xa5 xa5Var;
        xa5 xa5Var2 = this.S;
        if (xa5Var2 != null) {
            return xa5Var2;
        }
        xa5 xa5Var3 = this.T;
        if (xa5Var3 == null) {
            boolean z = this.U;
            ho0 ho0Var = this.V;
            if (z) {
                float f = ho0Var.i;
                int i = this.H;
                xa5Var = new xa5(0.0f, 0, 0.0f, 0, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f, (f + ho0Var.j) / 2.0f, or2.f(0.5f, i, this.I));
            } else {
                xa5Var = new xa5(ho0Var.i, this.H, ho0Var.j, this.I, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f);
            }
            this.T = xa5Var;
            return xa5Var;
        }
        return xa5Var3;
    }

    public final void o() {
        go0 go0Var = this.k0;
        if (go0Var != null) {
            go0Var.d();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        ho0 ho0Var = this.V;
        ho0Var.a.set(rect);
        ho0Var.a();
        o();
    }

    public final yhe p() {
        boolean z;
        go0 go0Var;
        cb5 cb5Var;
        boolean z2 = true;
        if (this.e0) {
            bb5 bb5Var = this.b;
            if (!bb5Var.a) {
                cb5Var = this.n;
            } else if (this.b0 && bb5Var.b && Build.VERSION.SDK_INT >= 33) {
                cb5Var = this.f;
            } else {
                cb5Var = this.h;
            }
            if (this.r != cb5Var) {
                this.r = cb5Var;
                go0 go0Var2 = this.k0;
                if (go0Var2 != null) {
                    go0Var2.h = true;
                }
            }
        }
        cb5 w = w(this.r);
        if (Color.alpha(this.y) == 255) {
            z = true;
        } else {
            z = false;
        }
        yhe yheVar = this.d0;
        if (yheVar != null && !this.e0 && this.f0 == w && this.g0 == z) {
            return yheVar;
        }
        this.e0 = false;
        this.f0 = w;
        this.g0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && (this.r instanceof jo0) && !(w instanceof hb5) && !(w instanceof gb5)) {
            go0 go0Var3 = this.k0;
            go0Var = go0Var3;
            if (go0Var3 == null) {
                go0 go0Var4 = new go0(this);
                go0Var4.g(this.s);
                go0Var4.f(this.c / 255.0f);
                go0Var4.d();
                this.k0 = go0Var4;
                go0Var = go0Var4;
            }
        } else {
            go0Var = k(w);
        }
        go0 go0Var5 = this.k0;
        if (go0Var5 != null) {
            if (go0Var != go0Var5 || !this.b0 || !this.b.b || i < 33) {
                z2 = false;
            }
            go0Var5.h(z2);
        }
        yhe yheVar2 = this.d0;
        if (yheVar2 != go0Var && yheVar2 != null) {
            yheVar2.a();
        }
        this.d0 = go0Var;
        return go0Var;
    }

    public final void q(ao0 ao0Var) {
        this.w = ao0Var;
        if (this.M < 0.0f) {
            this.M = this.Y;
            this.N = this.Z;
        }
        updateColors();
        if (ao0Var instanceof no0) {
            no0 no0Var = (no0) ao0Var;
            float f = no0Var.f;
            float f2 = no0Var.h;
            ho0 ho0Var = this.V;
            ho0Var.i = f;
            ho0Var.j = f2;
            this.T = null;
            float c = no0Var.c();
            float b = no0Var.b();
            this.Y = c;
            this.Z = b;
        }
    }

    public final void r(int i) {
        ho0 ho0Var = this.V;
        if (ho0Var.d != i) {
            ho0Var.d = i;
            ho0Var.a();
            o();
        }
    }

    public final void s(float f) {
        ho0 ho0Var = this.V;
        Arrays.fill(ho0Var.b, f);
        Arrays.fill(ho0Var.c, f);
        ho0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        ho0 ho0Var = this.V;
        float[] fArr = ho0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        ho0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        float f5;
        ho0 ho0Var = this.V;
        float[] fArr = ho0Var.b;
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
        float[] fArr2 = ho0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        ho0Var.a();
        o();
    }

    @Override
    public final void updateColors() {
        this.Q = n9c.b;
        ao0 ao0Var = this.w;
        if (ao0Var != null) {
            if (ao0Var instanceof bo0) {
                ((bo0) ao0Var).d();
            }
            this.y = this.w.i();
            this.x = this.w.B1();
            this.H = this.w.k0();
            this.I = this.w.F0();
            this.J = this.w.m1();
            this.K = this.w.y0();
            this.L = this.w.l1();
            ao0 ao0Var2 = this.w;
            if (ao0Var2 instanceof no0) {
                no0 no0Var = (no0) ao0Var2;
                float c = no0Var.c();
                float b = no0Var.b();
                this.Y = c;
                this.Z = b;
            } else if (ao0Var2.K0() >= 0.0f) {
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
            go0 go0Var = this.k0;
            if (go0Var != null) {
                go0Var.h = true;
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
