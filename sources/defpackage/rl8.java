package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.w;
public final class rl8 extends jd1 {
    private final Path w1;
    public final PhotoViewer x1;

    public rl8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, w wVar, uwa uwaVar, FrameLayout frameLayout, ule uleVar, tn0 tn0Var, zj8 zj8Var) {
        super(contextThemeWrapper, wVar, uwaVar, frameLayout, uleVar, tn0Var, zj8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.x1.w2();
    }

    @Override
    public final void B() {
        z();
        ql8 ql8Var = this.x1.Y1;
        if (ql8Var != null) {
            ql8Var.z();
        }
    }

    @Override
    public final boolean G() {
        fn8 fn8Var = this.x1.d;
        if (fn8Var != null && fn8Var.l()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        o41 o41Var = photoViewer.A7;
        if (o41Var != null && o41.x == o41Var) {
            return false;
        }
        return photoViewer.d2(photoViewer.i0);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        int i;
        int i2;
        canvas.save();
        this.w1.rewind();
        this.w1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.w1);
        PhotoViewer photoViewer = this.x1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.c2.getX()) + f2, ((-getY()) - photoViewer.c2.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        if (z) {
            i = -8882056;
        } else {
            i = -14277082;
        }
        int q1 = yle.q1(1.0f, i);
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
        int q12 = yle.q1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.P(canvas, xn0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (apa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final boolean l(float f, float f2) {
        if (!this.s0 && this.x1.w4 != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void w() {
        boolean z = true;
        this.Q.setReversed(true);
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        yv1 yv1Var = photoViewer.n4;
        bd1 bd1Var = this.Q;
        if (yv1Var != null) {
            bd1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            d97 adapter = this.Q.getAdapter();
            if (photoViewer.n4.e == null) {
                z = false;
            }
            adapter.i0 = z;
        } else {
            bd1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(euh.e(-1, -1, 51));
    }

    @Override
    public final void x(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl8.x(int):void");
    }

    @Override
    public final void y() {
        bd1 bd1Var = this.Q;
        if (bd1Var != null) {
            bd1Var.setTranslationY(getEditTextHeight());
        }
    }
}
