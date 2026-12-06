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
public final class oi8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public oi8(PhotoViewer photoViewer, byte b) {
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
                ze8 ze8Var = photoViewer.D1;
                if (ze8Var != null) {
                    boolean j = ze8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        qwb.s(imageView, svb.og, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                photoViewer.M1.i0(false);
                zi8 zi8Var = photoViewer.M1;
                zi8Var.U0.setTypeface(pd8.e(zi8Var.p1).j);
                zi8Var.z0.setVisibility(0);
                zi8Var.w0.setVisibility(0);
                zi8Var.x0.setVisibility(0);
                d48 d48Var = photoViewer.x4;
                d48Var.f = true;
                int childCount = d48Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    d48Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                c26 c26Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c26Var.b(z);
                c26 c26Var2 = photoViewer.L1;
                if (c26Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c26Var2.b(z2);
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
                wj8 wj8Var = photoViewer.d;
                if (wj8Var == null || !wj8Var.P()) {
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
                ul.e3(new k58(this, (byte) 26));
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
                        b58 b58Var = new b58(this, runnable, (byte) 28);
                        gw1Var.z6(b58Var);
                        ul.f3(b58Var, 1000L);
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
