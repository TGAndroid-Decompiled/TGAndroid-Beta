package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
public abstract class ns9 extends bs9 implements yt3 {
    public static Paint u0;
    public static ColorMatrixColorFilter v0;
    public final boolean c0;
    public final ImageReceiver d0;
    public final ImageReceiver e0;
    public Bitmap f0;
    public RadialProgress2 g0;
    public int h0;
    public int i0;
    public boolean j0;
    public final int k0;
    public int l0;
    public boolean m0;
    public boolean n0;
    public int o0;
    public int p0;
    public final int q0;
    public boolean r0;
    private final Path s0;
    public final bt9 t0;

    public ns9(ft9 ft9Var, Rect rect, int i, boolean z) {
        super(ft9Var, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.d0 = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.e0 = imageReceiver2;
        this.l0 = -1;
        this.q0 = nm.M(48.0f);
        this.s0 = new Path();
        this.t0 = new bt9();
        this.c0 = z;
        this.k0 = au3.q(ft9Var.a).k();
        imageReceiver.C1 = true;
        imageReceiver2.C1 = true;
        imageReceiver.k1 = new p77(this, (byte) 19);
    }

    @Override
    public final void B(int i, Rect rect) {
        int i2;
        Rect rect2 = this.b;
        int i3 = rect2.left;
        int i4 = (this.a.C - i3) - rect2.right;
        int i5 = this.h0;
        if (i4 > i5) {
            i2 = (i4 - i5) / 2;
        } else {
            i2 = 0;
        }
        int i6 = i2 + i3;
        int i7 = ((int) this.S) + rect2.top;
        rect.set(i6, i7, i5 + i6, this.i0 + i7);
    }

    @Override
    public final int C() {
        return 1;
    }

    @Override
    public final CharSequence E(int i) {
        int i2;
        if (r0()) {
            i2 = 2131753886;
        } else {
            i2 = 2131753901;
        }
        String M0 = ki6.M0(i2, null);
        if (s0() && !this.t0.b()) {
            return TextUtils.concat(M0, ", ", ki6.M0(2131744715, null));
        }
        return M0;
    }

    @Override
    public final void H(boolean z) {
        u0(false);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.i0 + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.h0 + rect.right;
    }

    @Override
    public final void T(String str) {
        RadialProgress2 radialProgress2 = this.g0;
        if (radialProgress2 != null) {
            radialProgress2.n(true, 1.0f);
        }
        if (q0() && (j0() || this.r0)) {
            k0(true);
        }
        u0(true);
    }

    @Override
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.n0(view);
        imageReceiver.H();
        View view2 = this.b0;
        ImageReceiver imageReceiver2 = this.e0;
        imageReceiver2.n0(view2);
        imageReceiver2.H();
        u0(false);
    }

    @Override
    public final boolean V(int i, View view) {
        if (s0()) {
            bt9 bt9Var = this.t0;
            if (!bt9Var.b && bt9Var.f == null) {
                ImageReceiver imageReceiver = this.d0;
                float f = imageReceiver.Q0;
                float f2 = imageReceiver.R0;
                bt9Var.c(this.b0, (f / 2.0f) + imageReceiver.O0, (f2 / 2.0f) + imageReceiver.P0, f, f2);
                return true;
            }
        }
        ft9 ft9Var = this.a;
        hd2 hd2Var = ft9Var.F;
        if (hd2Var != null) {
            hd2Var.a1(ft9Var.E, o0());
            return true;
        }
        return false;
    }

    @Override
    public final void W() {
        this.d0.J();
        this.e0.J();
        this.f0 = null;
        au3.q(this.a.a).v(this);
    }

    @Override
    public final void X(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns9.X(android.graphics.Canvas):void");
    }

    @Override
    public final boolean Z(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns9.Z(android.view.MotionEvent):boolean");
    }

    @Override
    public final int getObserverTag() {
        return this.k0;
    }

    @Override
    public final void j(long j, long j2) {
        float f;
        RadialProgress2 radialProgress2 = this.g0;
        if (radialProgress2 != null) {
            if (j2 <= 0) {
                f = 0.0f;
            } else {
                f = ((float) j) / ((float) j2);
            }
            radialProgress2.n(true, Math.min(1.0f, f));
        }
        if (this.l0 != 1) {
            u0(true);
        }
    }

    public boolean j0() {
        return true;
    }

    public abstract void k0(boolean z);

    public boolean l0() {
        if ((au3.q(this.a.a).m() & 1) != 0) {
            return true;
        }
        return false;
    }

    public abstract boolean m0();

    public final void n0() {
        boolean z;
        this.d0.g0(0.0f, 0.0f, this.h0, this.i0);
        int i = this.h0;
        int i2 = this.q0;
        this.o0 = (i - i2) / 2;
        this.p0 = (this.i0 - i2) / 2;
        boolean l0 = l0();
        this.j0 = l0;
        if (!l0 && !m0()) {
            z = false;
        } else {
            z = true;
        }
        k0(z);
    }

    public abstract TL_iv.PageBlock o0();

    public abstract String p0();

    public boolean q0() {
        return false;
    }

    public boolean r0() {
        return false;
    }

    public abstract boolean s0();

    public final void t0() {
        Bitmap m;
        ImageReceiver imageReceiver = this.e0;
        Bitmap m2 = imageReceiver.m();
        ImageReceiver imageReceiver2 = this.d0;
        if ((m2 == null || imageReceiver2.l() == null) && (m = imageReceiver2.m()) != null && !m.isRecycled()) {
            if (m != this.f0 || imageReceiver.m() == null) {
                this.f0 = m;
                imageReceiver.d0(Utilities.E(m, false));
                ColorMatrixColorFilter colorMatrixColorFilter = v0;
                if (colorMatrixColorFilter == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    nm.p2(colorMatrix, 0.9f);
                    nm.i(colorMatrix, 0.6f);
                    ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                    v0 = colorMatrixColorFilter2;
                    colorMatrixColorFilter = colorMatrixColorFilter2;
                }
                imageReceiver.r1 = colorMatrixColorFilter;
            }
        }
    }

    public final void u0(boolean z) {
        boolean z2;
        RadialProgress2 radialProgress2 = this.g0;
        View view = this.b0;
        int i = this.q0;
        if (radialProgress2 == null) {
            if (view != null) {
                RadialProgress2 radialProgress22 = new RadialProgress2(view, null);
                this.g0 = radialProgress22;
                radialProgress22.d = -1;
                radialProgress22.setColors(1711276032, 2130706432, -1, -2500135);
                RadialProgress2 radialProgress23 = this.g0;
                int i2 = this.o0;
                int i3 = this.p0;
                radialProgress23.o(i2, i3, i2 + i, i + i3);
            }
        } else if (view != null) {
            radialProgress2.l(view);
            RadialProgress2 radialProgress24 = this.g0;
            int i4 = this.o0;
            int i5 = this.p0;
            radialProgress24.o(i4, i5, i4 + i, i + i5);
        }
        String p0 = p0();
        if (TextUtils.isEmpty(p0)) {
            this.l0 = -1;
            RadialProgress2 radialProgress25 = this.g0;
            if (radialProgress25 != null) {
                radialProgress25.setIcon(4, false, false);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.d0;
        rn l = imageReceiver.l();
        if (l != null && (l.s() || imageReceiver.E())) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean m0 = m0();
        ft9 ft9Var = this.a;
        if (!m0 && (!q0() || !z2)) {
            au3.q(ft9Var.a).a(p0, null, this);
            float f = 0.0f;
            if (!this.j0 && !this.r0 && !og4.I(ft9Var.a).V(p0)) {
                if (r0()) {
                    this.l0 = 3;
                    RadialProgress2 radialProgress26 = this.g0;
                    if (radialProgress26 != null) {
                        radialProgress26.setIcon(0, true, z);
                    }
                } else {
                    this.l0 = 0;
                    RadialProgress2 radialProgress27 = this.g0;
                    if (radialProgress27 != null) {
                        radialProgress27.setIcon(2, true, z);
                    }
                }
            } else {
                this.l0 = 1;
                Float s = xt5.z().s(p0);
                if (s != null) {
                    f = s.floatValue();
                }
                RadialProgress2 radialProgress28 = this.g0;
                if (radialProgress28 != null) {
                    radialProgress28.setIcon(3, true, z);
                }
            }
            RadialProgress2 radialProgress29 = this.g0;
            if (radialProgress29 != null) {
                radialProgress29.n(false, f);
            }
        } else {
            au3.q(ft9Var.a).v(this);
            if (r0() && !z2) {
                this.l0 = 3;
                RadialProgress2 radialProgress210 = this.g0;
                if (radialProgress210 != null) {
                    radialProgress210.setIcon(0, false, z);
                }
            } else if (q0() && !z2 && !j0() && !this.r0) {
                this.l0 = 2;
                RadialProgress2 radialProgress211 = this.g0;
                if (radialProgress211 != null) {
                    radialProgress211.setIcon(8, false, z);
                }
            } else {
                this.l0 = -1;
                RadialProgress2 radialProgress212 = this.g0;
                if (radialProgress212 != null) {
                    radialProgress212.setIcon(4, false, z);
                }
            }
        }
        View view2 = this.b0;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    public final void v0(ImageReceiver imageReceiver, boolean z) {
        int M;
        int i;
        if (z) {
            imageReceiver.o0(0);
            return;
        }
        int i2 = fna.U0;
        if (i2 > 2) {
            M = nm.M(i2 - 2);
        } else {
            M = nm.M(i2);
        }
        int min = Math.min(nm.M(3.0f), M);
        ft9 ft9Var = this.a;
        if (ft9Var.C()) {
            imageReceiver.o0(nm.M(12.0f));
            return;
        }
        boolean z2 = this.c0;
        if (z2 && !ft9Var.A() && (ft9Var.D() || !ft9Var.F())) {
            i = M;
        } else {
            i = min;
        }
        if (!z2 || (ft9Var.D() && ft9Var.F())) {
            M = min;
        }
        imageReceiver.p0(i, M, min, min);
    }

    @Override
    public final void n(long j, long j2) {
    }
}
