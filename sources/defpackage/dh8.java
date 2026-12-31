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
public final class dh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public dh8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        s12 s12Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                pd8 pd8Var = photoViewer.G1;
                if (pd8Var != null) {
                    boolean j = pd8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        bwe.s(imageView, ave.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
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
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.r2();
                return;
            case 3:
                photoViewer.P1.i0(false);
                oh8 oh8Var = photoViewer.P1;
                oh8Var.Y0.setTypeface(jc8.e(oh8Var.u1).j);
                oh8Var.D0.setVisibility(0);
                oh8Var.A0.setVisibility(0);
                oh8Var.B0.setVisibility(0);
                t38 t38Var = photoViewer.A4;
                t38Var.f = true;
                int childCount = t38Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    t38Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                d16 d16Var = photoViewer.c0().P;
                if (photoViewer.w4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                d16Var.b(z);
                d16 d16Var2 = photoViewer.O1;
                if (d16Var2 != null) {
                    if (photoViewer.w4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d16Var2.b(z2);
                }
                photoViewer.q6 = -1;
                float A1 = photoViewer.A1(false);
                photoViewer.c6 = A1;
                photoViewer.g6 = A1;
                photoViewer.e6 = 0.0f;
                photoViewer.f6 = 0.0f;
                photoViewer.K2(A1);
                photoViewer.x2 = true;
                photoViewer.i0.invalidate();
                ki8 ki8Var = photoViewer.d;
                if (ki8Var == null || !ki8Var.P()) {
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
                pm.h3(new ke8(this, (byte) 9));
                return;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    wu1 wu1Var = photoViewer.n4;
                    if (wu1Var == null && (s12Var = photoViewer.e2) != null) {
                        e eVar = s12Var.n1;
                        if (eVar instanceof wu1) {
                            wu1Var = (wu1) eVar;
                        }
                    }
                    if (wu1Var != null) {
                        y78 y78Var = new y78(this, runnable, (byte) 19);
                        wu1Var.G6(y78Var);
                        pm.i3(y78Var, 1000L);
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
