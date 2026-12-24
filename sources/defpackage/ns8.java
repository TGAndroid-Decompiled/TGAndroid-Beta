package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;
public final class ns8 extends xe1 {
    private final Path w1;
    public final PhotoViewer x1;

    public ns8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, i6b i6bVar, FrameLayout frameLayout, h8c h8cVar, to0 to0Var, vq8 vq8Var) {
        super(contextThemeWrapper, zVar, i6bVar, frameLayout, h8cVar, to0Var, vq8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.x1.w2();
    }

    @Override
    public final void B() {
        z();
        ms8 ms8Var = this.x1.Y1;
        if (ms8Var != null) {
            ms8Var.z();
        }
    }

    @Override
    public final boolean G() {
        cu8 cu8Var = this.x1.d;
        if (cu8Var != null && cu8Var.l()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        w51 w51Var = photoViewer.w7;
        if (w51Var != null && w51.x == w51Var) {
            return false;
        }
        return photoViewer.d2(photoViewer.i0);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h(xo0 xo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int q1 = l8c.q1(1.0f, i);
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
        int q12 = l8c.q1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, xo0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (yxa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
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
        yx1 yx1Var = photoViewer.n4;
        pe1 pe1Var = this.Q;
        if (yx1Var != null) {
            pe1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.x8);
            cf7 adapter = this.Q.getAdapter();
            if (photoViewer.n4.e == null) {
                z = false;
            }
            adapter.i0 = z;
        } else {
            pe1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(mgf.e(-1, -1, 51));
    }

    @Override
    public final void x(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns8.x(int):void");
    }

    @Override
    public final void y() {
        pe1 pe1Var = this.Q;
        if (pe1Var != null) {
            pe1Var.setTranslationY(getEditTextHeight());
        }
    }
}
