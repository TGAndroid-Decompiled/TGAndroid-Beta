package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;
public final class sg8 extends uc1 {
    private final Path t1;
    public final PhotoViewer u1;

    public sg8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, psa psaVar, FrameLayout frameLayout, stb stbVar, rm0 rm0Var, ze8 ze8Var) {
        super(contextThemeWrapper, zVar, psaVar, frameLayout, stbVar, rm0Var, ze8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.u1.v2();
    }

    @Override
    public final void B() {
        z();
        rg8 rg8Var = this.u1.V1;
        if (rg8Var != null) {
            rg8Var.z();
        }
    }

    @Override
    public final boolean G() {
        hi8 hi8Var = this.u1.d;
        if (hi8Var != null && hi8Var.l()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        u31 u31Var = photoViewer.t7;
        if (u31Var != null && u31.x == u31Var) {
            return false;
        }
        return photoViewer.c2(photoViewer.f0);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h(vm0 vm0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        int i;
        int i2;
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Z1.getX()) + f2, ((-getY()) - photoViewer.Z1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        if (z) {
            i = -8882056;
        } else {
            i = -14277082;
        }
        int p1 = wtb.p1(1.0f, i);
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
        int p12 = wtb.p1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, vm0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (mka.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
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
    public final void w() {
        boolean z = true;
        this.N.setReversed(true);
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        cw1 cw1Var = photoViewer.k4;
        mc1 mc1Var = this.N;
        if (cw1Var != null) {
            mc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            q57 adapter = this.N.getAdapter();
            if (photoViewer.k4.e == null) {
                z = false;
            }
            adapter.f0 = z;
        } else {
            mc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
        this.N.setLayoutParams(sye.e(-1, -1, 51));
    }

    @Override
    public final void x(int r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg8.x(int):void");
    }

    @Override
    public final void y() {
        mc1 mc1Var = this.N;
        if (mc1Var != null) {
            mc1Var.setTranslationY(getEditTextHeight());
        }
    }
}
