package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;
public final class ik8 extends hd1 {
    private final Path t1;
    public final PhotoViewer u1;

    public ik8(PhotoViewer photoViewer, Context context, z zVar, pwa pwaVar, FrameLayout frameLayout, cyb cybVar, cn0 cn0Var, ri8 ri8Var) {
        super(context, zVar, pwaVar, frameLayout, cybVar, cn0Var, ri8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.u1.v2();
    }

    @Override
    public final void B() {
        z();
        jk8 jk8Var = this.u1.W1;
        if (jk8Var != null) {
            jk8Var.z();
        }
    }

    @Override
    public final boolean G() {
        am8 am8Var = this.u1.d;
        if (am8Var != null && am8Var.l()) {
            return true;
        }
        return false;
    }

    public final void I() {
        boolean z;
        PhotoViewer photoViewer = this.u1;
        am8 am8Var = photoViewer.d;
        if (am8Var != null && am8Var.l() && (photoViewer.V1.M.c() || (!photoViewer.s1 && !TextUtils.isEmpty(photoViewer.d0().getText())))) {
            z = true;
        } else {
            z = false;
        }
        D(z, true);
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        e41 e41Var = photoViewer.t7;
        if (e41Var != null && e41.x == e41Var) {
            return false;
        }
        return photoViewer.c2(photoViewer.f0);
    }

    @Override
    public final void h(gn0 gn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        int i;
        int i2;
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Y1.getX()) + f2, ((-getY()) - photoViewer.Y1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        if (z) {
            i = -8882056;
        } else {
            i = -14277082;
        }
        int p1 = gyb.p1(1.0f, i);
        boolean z3 = false;
        if (z2) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 855638016;
            }
        } else {
            i2 = 1140850688;
        }
        int p12 = gyb.p1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, gn0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (joa.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final boolean l(float f, float f2) {
        if (!this.p0 && this.u1.t4 != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override
    public final void u(float f) {
        int i;
        int i2;
        super.u(f);
        PhotoViewer photoViewer = this.u1;
        e7 e7Var = photoViewer.f1;
        float f2 = 1.0f - f;
        int i3 = 0;
        if (e7Var.getTag() != null) {
            i = 1;
        } else {
            i = 0;
        }
        e7Var.setAlpha(i * f2);
        og6 og6Var = photoViewer.g1;
        if (og6Var.getTag() != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        og6Var.setAlpha(i2 * f2);
        FrameLayout frameLayout = photoViewer.Y7;
        if (frameLayout.getTag() != null) {
            i3 = 1;
        }
        frameLayout.setAlpha(f2 * i3);
    }

    @Override
    public final void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        gw1 gw1Var = photoViewer.k4;
        zc1 zc1Var = this.N;
        boolean z = true;
        if (gw1Var != null) {
            zc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            z77 adapter = this.N.getAdapter();
            if (photoViewer.k4.e == null) {
                z = false;
            }
            adapter.f0 = z;
        } else {
            zc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
    }

    @Override
    public final void x(int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ik8.x(int):void");
    }

    @Override
    public final void y() {
        zc1 zc1Var = this.N;
        if (zc1Var != null) {
            zc1Var.setTranslationY(((-getEditTextHeight()) - bm.M(14.0f)) - this.M.l);
        }
    }
}
