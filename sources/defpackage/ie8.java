package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class ie8 extends te8 {
    public final byte p0;
    public final ap7 q0;

    public ie8(ap7 ap7Var, Context context, we8 we8Var, FrameLayout frameLayout, byte b) {
        super(context, we8Var, frameLayout);
        this.p0 = b;
        this.q0 = ap7Var;
    }

    @Override
    public final boolean D() {
        switch (this.p0) {
            case 0:
                return !((PhotoViewer) this.q0).s;
            default:
                return super.D();
        }
    }

    @Override
    public final void E() {
        switch (this.p0) {
            case 1:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.q0;
                if (secretMediaViewer.K && getScrollY() <= 0) {
                    gl.e3(secretMediaViewer.q1, 3000L);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void F() {
        switch (this.p0) {
            case 1:
                gl.r(((SecretMediaViewer) this.q0).q1);
                return;
            default:
                return;
        }
    }

    @Override
    public final void G() {
        boolean z;
        switch (this.p0) {
            case 1:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.q0;
                if (secretMediaViewer.J0 == null) {
                    if (getScrollY() < getMeasuredHeight() / 3.0f && secretMediaViewer.j0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    secretMediaViewer.l(z, true);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void invalidate() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        switch (this.p0) {
            case 0:
                super.invalidate();
                PhotoViewer photoViewer = (PhotoViewer) this.q0;
                kd8[] kd8VarArr = photoViewer.X0;
                ImageView[] imageViewArr = photoViewer.y3;
                if (photoViewer.K) {
                    int scrollY = getScrollY();
                    float translationY = photoViewer.R1.getTranslationY();
                    float f = 0.0f;
                    if (scrollY == 0 && translationY == 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (scrollY == 0 && translationY == 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z) {
                        int b = kd8VarArr[0].b() + kd8VarArr[0].j;
                        if (D()) {
                            i = gl.m;
                        } else {
                            i = 0;
                        }
                        int top = (((photoViewer.a2.getTop() + ((int) translationY)) - scrollY) + (a.getCurrentActionBarHeight() + i)) - gl.M(12.0f);
                        if (top > gl.M(32.0f) + ((int) imageViewArr[0].getY())) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (top > b) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 = z3;
                    }
                    if (photoViewer.z3) {
                        if (imageViewArr[0].getTag() != null && ((Integer) imageViewArr[0].getTag()).intValue() == 3 && z2) {
                            imageViewArr[0].setTag(2);
                            imageViewArr[0].animate().alpha(1.0f).setDuration(150L).setListener(new la8(this, (byte) 6)).start();
                        } else if (imageViewArr[0].getTag() == null && !z2) {
                            imageViewArr[0].setTag(3);
                            imageViewArr[0].animate().alpha(0.0f).setListener(null).setDuration(150L).start();
                        }
                    }
                    kd8 kd8Var = kd8VarArr[0];
                    if (z) {
                        f = 1.0f;
                    }
                    kd8Var.e(2, f, true);
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }
}
