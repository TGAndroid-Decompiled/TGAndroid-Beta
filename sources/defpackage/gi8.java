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
public final class gi8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public gi8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        w22 w22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                se8 se8Var = photoViewer.D1;
                if (se8Var != null) {
                    boolean j = se8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        jwb.s(imageView, lvb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.f6 = 0.0f;
                    photoViewer.f0.invalidate();
                    return;
                }
                return;
            case 1:
                photoViewer.t3 = null;
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q2();
                return;
            case 3:
                photoViewer.M1.q0(false);
                ri8 ri8Var = photoViewer.M1;
                ri8Var.o1.setTypeface(id8.e(ri8Var.J1).j);
                ri8Var.T0.setVisibility(0);
                ri8Var.Q0.setVisibility(0);
                ri8Var.R0.setVisibility(0);
                x38 x38Var = photoViewer.x4;
                x38Var.f = true;
                int childCount = x38Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    x38Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                x16 x16Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                x16Var.b(z);
                x16 x16Var2 = photoViewer.L1;
                if (x16Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    x16Var2.b(z2);
                }
                photoViewer.n6 = -1;
                float z1 = photoViewer.z1(false);
                photoViewer.Z5 = z1;
                photoViewer.d6 = z1;
                photoViewer.b6 = 0.0f;
                photoViewer.c6 = 0.0f;
                photoViewer.I2(z1);
                photoViewer.u2 = true;
                photoViewer.f0.invalidate();
                oj8 oj8Var = photoViewer.d;
                if (oj8Var == null || !oj8Var.P()) {
                    photoViewer.W0();
                    return;
                }
                return;
            case 4:
                AnimatorSet animatorSet = photoViewer.C1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.p1.setVisibility(8);
                    photoViewer.C1 = null;
                    return;
                }
                return;
            case 5:
                pl.e3(new s58(this, (byte) 25));
                return;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    bw1 bw1Var = photoViewer.k4;
                    if (bw1Var == null && (w22Var = photoViewer.b2) != null) {
                        e eVar = w22Var.k1;
                        if (eVar instanceof bw1) {
                            bw1Var = (bw1) eVar;
                        }
                    }
                    if (bw1Var != null) {
                        s38 s38Var = new s38(this, runnable, (byte) 28);
                        bw1Var.z6(s38Var);
                        pl.f3(s38Var, 1000L);
                        return;
                    }
                    runnable.run();
                    photoViewer.o4 = null;
                    return;
                }
                return;
            case 7:
                photoViewer.o6 = null;
                photoViewer.f0.invalidate();
                return;
            case 8:
                photoViewer.y3[0].setTag(null);
                return;
            default:
                photoViewer.y3[0].setTag(null);
                return;
        }
    }
}
