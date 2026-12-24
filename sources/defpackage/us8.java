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
public final class us8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public us8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        a52 a52Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                fp8 fp8Var = photoViewer.G1;
                if (fp8Var != null) {
                    boolean j = fp8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        n9c.s(imageView, l8c.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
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
                photoViewer.P1.i0(false);
                ft8 ft8Var = photoViewer.P1;
                ft8Var.Y0.setTypeface(vn8.e(ft8Var.u1).j);
                ft8Var.D0.setVisibility(0);
                ft8Var.A0.setVisibility(0);
                ft8Var.B0.setVisibility(0);
                ke8 ke8Var = photoViewer.A4;
                ke8Var.f = true;
                int childCount = ke8Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ke8Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                sa6 sa6Var = photoViewer.d0().P;
                if (photoViewer.w4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                sa6Var.b(z);
                sa6 sa6Var2 = photoViewer.O1;
                if (sa6Var2 != null) {
                    if (photoViewer.w4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sa6Var2.b(z2);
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
                cu8 cu8Var = photoViewer.d;
                if (cu8Var == null || !cu8Var.P()) {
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
                cn.g3(new aq8(this, (byte) 8));
                return;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    yx1 yx1Var = photoViewer.n4;
                    if (yx1Var == null && (a52Var = photoViewer.e2) != null) {
                        e eVar = a52Var.n1;
                        if (eVar instanceof yx1) {
                            yx1Var = (yx1) eVar;
                        }
                    }
                    if (yx1Var != null) {
                        bj8 bj8Var = new bj8(this, runnable, (byte) 17);
                        yx1Var.F6(bj8Var);
                        cn.h3(bj8Var, 1000L);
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
