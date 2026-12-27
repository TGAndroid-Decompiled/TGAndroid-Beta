package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ps8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public ps8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        t42 t42Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                bp8 bp8Var = photoViewer.G1;
                if (bp8Var != null) {
                    boolean j = bp8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        qsd.s(imageView, ord.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.i6 = 0.0f;
                    photoViewer.i0.invalidate();
                    return;
                }
                return;
            case 1:
                photoViewer.w3 = null;
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.r2();
                return;
            case 3:
                photoViewer.P1.j0(false);
                bt8 bt8Var = photoViewer.P1;
                bt8Var.Y0.setTypeface(rn8.e(bt8Var.u1).j);
                bt8Var.D0.setVisibility(0);
                bt8Var.A0.setVisibility(0);
                bt8Var.B0.setVisibility(0);
                fe8 fe8Var = photoViewer.A4;
                fe8Var.f = true;
                int childCount = fe8Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    fe8Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                ka6 ka6Var = photoViewer.d0().P;
                if (photoViewer.w4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ka6Var.b(z);
                ka6 ka6Var2 = photoViewer.O1;
                if (ka6Var2 != null) {
                    if (photoViewer.w4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ka6Var2.b(z2);
                }
                photoViewer.q6 = -1;
                float A1 = photoViewer.A1(false);
                photoViewer.c6 = A1;
                photoViewer.g6 = A1;
                photoViewer.e6 = 0.0f;
                photoViewer.f6 = 0.0f;
                photoViewer.J2(A1);
                photoViewer.x2 = true;
                photoViewer.i0.invalidate();
                yt8 yt8Var = photoViewer.d;
                if (yt8Var == null || !yt8Var.P()) {
                    photoViewer.X0();
                    return;
                }
                return;
            case 4:
                AnimatorSet animatorSet = photoViewer.F1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.s1.setVisibility(8);
                    photoViewer.F1 = null;
                    return;
                }
                return;
            case 5:
                an.h3(new vp8(this, (byte) 8));
                return;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    rx1 rx1Var = photoViewer.n4;
                    if (rx1Var == null && (t42Var = photoViewer.e2) != null) {
                        e eVar = t42Var.n1;
                        if (eVar instanceof rx1) {
                            rx1Var = (rx1) eVar;
                        }
                    }
                    if (rx1Var != null) {
                        wi8 wi8Var = new wi8(this, runnable, (byte) 17);
                        rx1Var.G6(wi8Var);
                        an.i3(wi8Var, 1000L);
                        return;
                    }
                    runnable.run();
                    photoViewer.r4 = null;
                    return;
                }
                return;
            case 7:
                photoViewer.r6 = null;
                photoViewer.i0.invalidate();
                return;
            case 8:
                photoViewer.B3[0].setTag(null);
                return;
            default:
                photoViewer.B3[0].setTag(null);
                return;
        }
    }
}
