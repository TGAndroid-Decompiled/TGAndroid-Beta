package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;
public final class is8 extends re1 {
    private final Path w1;
    public final PhotoViewer x1;

    public is8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, b6b b6bVar, FrameLayout frameLayout, krd krdVar, po0 po0Var, qq8 qq8Var) {
        super(contextThemeWrapper, zVar, b6bVar, frameLayout, krdVar, po0Var, qq8Var);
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
        hs8 hs8Var = this.x1.Y1;
        if (hs8Var != null) {
            hs8Var.z();
        }
    }

    @Override
    public final boolean G() {
        yt8 yt8Var = this.x1.d;
        if (yt8Var != null && yt8Var.l()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        q51 q51Var = photoViewer.w7;
        if (q51Var != null && q51.x == q51Var) {
            return false;
        }
        return photoViewer.d2(photoViewer.i0);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h(to0 to0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int q1 = ord.q1(1.0f, i);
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
        int q12 = ord.q1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, to0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (pxa.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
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
        rx1 rx1Var = photoViewer.n4;
        je1 je1Var = this.Q;
        if (rx1Var != null) {
            je1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            ue7 adapter = this.Q.getAdapter();
            if (photoViewer.n4.e == null) {
                z = false;
            }
            adapter.i0 = z;
        } else {
            je1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(tzg.e(-1, -1, 51));
    }

    @Override
    public final void x(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is8.x(int):void");
    }

    @Override
    public final void y() {
        je1 je1Var = this.Q;
        if (je1Var != null) {
            je1Var.setTranslationY(getEditTextHeight());
        }
    }
}
