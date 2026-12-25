package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;
public final class nr8 extends ve1 {
    private final Path w1;
    public final PhotoViewer x1;

    public nr8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, j5b j5bVar, FrameLayout frameLayout, z6c z6cVar, so0 so0Var, vp8 vp8Var) {
        super(contextThemeWrapper, zVar, j5bVar, frameLayout, z6cVar, so0Var, vp8Var);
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
        mr8 mr8Var = this.x1.Y1;
        if (mr8Var != null) {
            mr8Var.z();
        }
    }

    @Override
    public final boolean G() {
        ct8 ct8Var = this.x1.d;
        if (ct8Var != null && ct8Var.l()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        u51 u51Var = photoViewer.w7;
        if (u51Var != null && u51.x == u51Var) {
            return false;
        }
        return photoViewer.d2(photoViewer.i0);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h(wo0 wo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int q1 = d7c.q1(1.0f, i);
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
        int q12 = d7c.q1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, wo0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (xwa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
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
        wx1 wx1Var = photoViewer.n4;
        ne1 ne1Var = this.Q;
        if (wx1Var != null) {
            ne1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.x8);
            ne7 adapter = this.Q.getAdapter();
            if (photoViewer.n4.e == null) {
                z = false;
            }
            adapter.i0 = z;
        } else {
            ne1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(eff.e(-1, -1, 51));
    }

    @Override
    public final void x(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr8.x(int):void");
    }

    @Override
    public final void y() {
        ne1 ne1Var = this.Q;
        if (ne1Var != null) {
            ne1Var.setTranslationY(getEditTextHeight());
        }
    }
}
