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
public final class jg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public jg8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        j22 j22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                uc8 uc8Var = photoViewer.D1;
                if (uc8Var != null) {
                    boolean j = uc8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        cub.s(imageView, etb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                photoViewer.M1.o0(false);
                ug8 ug8Var = photoViewer.M1;
                ug8Var.k1.setTypeface(kb8.e(ug8Var.F1).j);
                ug8Var.P0.setVisibility(0);
                ug8Var.M0.setVisibility(0);
                ug8Var.N0.setVisibility(0);
                z18 z18Var = photoViewer.x4;
                z18Var.f = true;
                int childCount = z18Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    z18Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                s06 s06Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                s06Var.b(z);
                s06 s06Var2 = photoViewer.L1;
                if (s06Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s06Var2.b(z2);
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
                rh8 rh8Var = photoViewer.d;
                if (rh8Var == null || !rh8Var.P()) {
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
                gl.d3(new f58(this, (byte) 22));
                return;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    ov1 ov1Var = photoViewer.k4;
                    if (ov1Var == null && (j22Var = photoViewer.b2) != null) {
                        e eVar = j22Var.k1;
                        if (eVar instanceof ov1) {
                            ov1Var = (ov1) eVar;
                        }
                    }
                    if (ov1Var != null) {
                        n68 n68Var = new n68(this, runnable, (byte) 18);
                        ov1Var.z6(n68Var);
                        gl.e3(n68Var, 1000L);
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
