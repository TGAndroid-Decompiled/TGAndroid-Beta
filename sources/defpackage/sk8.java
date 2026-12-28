package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class sk8 extends dl8 {
    public final byte s0;
    public final uv7 t0;

    public sk8(uv7 uv7Var, Context context, gl8 gl8Var, FrameLayout frameLayout, byte b) {
        super(context, gl8Var, frameLayout);
        this.s0 = b;
        this.t0 = uv7Var;
    }

    @Override
    public final boolean D() {
        switch (this.s0) {
            case 0:
                return !((PhotoViewer) this.t0).s;
            default:
                return super.D();
        }
    }

    @Override
    public final void E() {
        switch (this.s0) {
            case 1:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.t0;
                if (secretMediaViewer.N && getScrollY() <= 0) {
                    nm.i3(secretMediaViewer.t1, 3000L);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void F() {
        switch (this.s0) {
            case 1:
                nm.r(((SecretMediaViewer) this.t0).t1);
                return;
            default:
                return;
        }
    }

    @Override
    public final void G() {
        boolean z;
        switch (this.s0) {
            case 1:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.t0;
                if (secretMediaViewer.M0 == null) {
                    if (getScrollY() < getMeasuredHeight() / 3.0f && secretMediaViewer.m0) {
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
        switch (this.s0) {
            case 0:
                super.invalidate();
                PhotoViewer photoViewer = (PhotoViewer) this.t0;
                uj8[] uj8VarArr = photoViewer.a1;
                ImageView[] imageViewArr = photoViewer.B3;
                if (photoViewer.N) {
                    int scrollY = getScrollY();
                    float translationY = photoViewer.U1.getTranslationY();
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
                        int b = uj8VarArr[0].b() + uj8VarArr[0].j;
                        if (D()) {
                            i = nm.m;
                        } else {
                            i = 0;
                        }
                        int top = (((photoViewer.d2.getTop() + ((int) translationY)) - scrollY) + (a.getCurrentActionBarHeight() + i)) - nm.M(12.0f);
                        if (top > nm.M(32.0f) + ((int) imageViewArr[0].getY())) {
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
                    if (photoViewer.C3) {
                        if (imageViewArr[0].getTag() != null && ((Integer) imageViewArr[0].getTag()).intValue() == 3 && z2) {
                            imageViewArr[0].setTag(2);
                            imageViewArr[0].animate().alpha(1.0f).setDuration(150L).setListener(new gx7(this, (byte) 18)).start();
                        } else if (imageViewArr[0].getTag() == null && !z2) {
                            imageViewArr[0].setTag(3);
                            imageViewArr[0].animate().alpha(0.0f).setListener(null).setDuration(150L).start();
                        }
                    }
                    uj8 uj8Var = uj8VarArr[0];
                    if (z) {
                        f = 1.0f;
                    }
                    uj8Var.e(2, f, true);
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }
}
