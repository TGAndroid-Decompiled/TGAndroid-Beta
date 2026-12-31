package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.w;
public final class vg8 extends uc1 {
    private final Path w1;
    public final PhotoViewer x1;

    public vg8(PhotoViewer photoViewer, Context context, w wVar, cqa cqaVar, FrameLayout frameLayout, wue wueVar, nn0 nn0Var, ef8 ef8Var) {
        super(context, wVar, cqaVar, frameLayout, wueVar, nn0Var, ef8Var);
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
        wg8 wg8Var = this.x1.Z1;
        if (wg8Var != null) {
            wg8Var.z();
        }
    }

    @Override
    public final boolean G() {
        ki8 ki8Var = this.x1.d;
        if (ki8Var != null && ki8Var.l()) {
            return true;
        }
        return false;
    }

    public final void I() {
        boolean z;
        PhotoViewer photoViewer = this.x1;
        ki8 ki8Var = photoViewer.d;
        if (ki8Var != null && ki8Var.l() && (photoViewer.Y1.P.c() || (!photoViewer.v1 && !TextUtils.isEmpty(photoViewer.c0().getText())))) {
            z = true;
        } else {
            z = false;
        }
        D(z, true);
    }

    @Override
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        c41 c41Var = photoViewer.A7;
        if (c41Var != null && c41.x == c41Var) {
            return false;
        }
        return photoViewer.d2(photoViewer.i0);
    }

    @Override
    public final void h(rn0 rn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        int i;
        int i2;
        canvas.save();
        this.w1.rewind();
        this.w1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.w1);
        PhotoViewer photoViewer = this.x1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.b2.getX()) + f2, ((-getY()) - photoViewer.b2.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        if (z) {
            i = -8882056;
        } else {
            i = -14277082;
        }
        int q1 = ave.q1(1.0f, i);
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
        int q12 = ave.q1(1.0f, i2);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.O(canvas, rn0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (oia.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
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
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override
    public final void u(float f) {
        int i;
        int i2;
        super.u(f);
        PhotoViewer photoViewer = this.x1;
        e7 e7Var = photoViewer.i1;
        float f2 = 1.0f - f;
        int i3 = 0;
        if (e7Var.getTag() != null) {
            i = 1;
        } else {
            i = 0;
        }
        e7Var.setAlpha(i * f2);
        ed6 ed6Var = photoViewer.j1;
        if (ed6Var.getTag() != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        ed6Var.setAlpha(i2 * f2);
        FrameLayout frameLayout = photoViewer.f8;
        if (frameLayout.getTag() != null) {
            i3 = 1;
        }
        frameLayout.setAlpha(f2 * i3);
    }

    @Override
    public final void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        wu1 wu1Var = photoViewer.n4;
        mc1 mc1Var = this.Q;
        boolean z = true;
        if (wu1Var != null) {
            mc1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            d57 adapter = this.Q.getAdapter();
            if (photoViewer.n4.e == null) {
                z = false;
            }
            adapter.i0 = z;
        } else {
            mc1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
    }

    @Override
    public final void x(int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg8.x(int):void");
    }

    @Override
    public final void y() {
        mc1 mc1Var = this.Q;
        if (mc1Var != null) {
            mc1Var.setTranslationY(((-getEditTextHeight()) - pm.M(14.0f)) - this.P.l);
        }
    }
}
