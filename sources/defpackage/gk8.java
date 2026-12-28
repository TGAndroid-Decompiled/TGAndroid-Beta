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
public final class gk8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public gk8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        v22 v22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                sg8 sg8Var = photoViewer.G1;
                if (sg8Var != null) {
                    boolean j = sg8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        cke.s(imageView, aje.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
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
                rk8 rk8Var = photoViewer.P1;
                rk8Var.Y0.setTypeface(nf8.e(rk8Var.u1).j);
                rk8Var.D0.setVisibility(0);
                rk8Var.A0.setVisibility(0);
                rk8Var.B0.setVisibility(0);
                l68 l68Var = photoViewer.A4;
                l68Var.f = true;
                int childCount = l68Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    l68Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                n46 n46Var = photoViewer.e0().P;
                if (photoViewer.w4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                n46Var.b(z);
                n46 n46Var2 = photoViewer.O1;
                if (n46Var2 != null) {
                    if (photoViewer.w4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    n46Var2.b(z2);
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
                nl8 nl8Var = photoViewer.d;
                if (nl8Var == null || !nl8Var.P()) {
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
                nm.h3(new hh8(this, (byte) 10));
                return;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    yv1 yv1Var = photoViewer.n4;
                    if (yv1Var == null && (v22Var = photoViewer.e2) != null) {
                        e eVar = v22Var.n1;
                        if (eVar instanceof yv1) {
                            yv1Var = (yv1) eVar;
                        }
                    }
                    if (yv1Var != null) {
                        nd8 nd8Var = new nd8(this, runnable, (byte) 14);
                        yv1Var.G6(nd8Var);
                        nm.i3(nd8Var, 1000L);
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
