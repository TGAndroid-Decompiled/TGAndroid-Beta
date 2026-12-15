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
public final class nk8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public nk8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        b32 b32Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                ah8 ah8Var = photoViewer.D1;
                if (ah8Var != null) {
                    boolean j = ah8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        ezb.s(imageView, cyb.ig, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.q2();
                return;
            case 3:
                photoViewer.M1.i0(false);
                yk8 yk8Var = photoViewer.M1;
                yk8Var.V0.setTypeface(qf8.e(yk8Var.q1).j);
                yk8Var.A0.setVisibility(0);
                yk8Var.x0.setVisibility(0);
                yk8Var.y0.setVisibility(0);
                e68 e68Var = photoViewer.x4;
                e68Var.f = true;
                int childCount = e68Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    e68Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                d46 d46Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                d46Var.b(z);
                d46 d46Var2 = photoViewer.L1;
                if (d46Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d46Var2.b(z2);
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
                xl8 xl8Var = photoViewer.d;
                if (xl8Var == null || !xl8Var.P()) {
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
                bm.f3(new gl8(this, (byte) 0));
                return;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    gw1 gw1Var = photoViewer.k4;
                    if (gw1Var == null && (b32Var = photoViewer.b2) != null) {
                        e eVar = b32Var.k1;
                        if (eVar instanceof gw1) {
                            gw1Var = (gw1) eVar;
                        }
                    }
                    if (gw1Var != null) {
                        el8 el8Var = new el8(this, runnable, (byte) 2);
                        gw1Var.y6(el8Var);
                        bm.g3(el8Var, 1000L);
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
