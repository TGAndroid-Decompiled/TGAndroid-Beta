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
public final class gr8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public gr8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        d42 d42Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                tn8 tn8Var = photoViewer.G1;
                if (tn8Var != null) {
                    boolean j = tn8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        m7c.s(imageView, j6c.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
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
                photoViewer.q2();
                return;
            case 3:
                photoViewer.P1.i0(false);
                sr8 sr8Var = photoViewer.P1;
                sr8Var.Y0.setTypeface(jm8.e(sr8Var.t1).j);
                sr8Var.D0.setVisibility(0);
                sr8Var.A0.setVisibility(0);
                sr8Var.B0.setVisibility(0);
                vc8 vc8Var = photoViewer.A4;
                vc8Var.f = true;
                int childCount = vc8Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    vc8Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                k96 k96Var = photoViewer.c0().P;
                if (photoViewer.w4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                k96Var.b(z);
                k96 k96Var2 = photoViewer.O1;
                if (k96Var2 != null) {
                    if (photoViewer.w4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k96Var2.b(z2);
                }
                photoViewer.q6 = -1;
                float z1 = photoViewer.z1(false);
                photoViewer.c6 = z1;
                photoViewer.g6 = z1;
                photoViewer.e6 = 0.0f;
                photoViewer.f6 = 0.0f;
                photoViewer.I2(z1);
                photoViewer.x2 = true;
                photoViewer.i0.invalidate();
                ps8 ps8Var = photoViewer.d;
                if (ps8Var == null || !ps8Var.P()) {
                    photoViewer.W0();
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
                cm.f3(new pr8(this, (byte) 2));
                return;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    zw1 zw1Var = photoViewer.n4;
                    if (zw1Var == null && (d42Var = photoViewer.e2) != null) {
                        e eVar = d42Var.n1;
                        if (eVar instanceof zw1) {
                            zw1Var = (zw1) eVar;
                        }
                    }
                    if (zw1Var != null) {
                        ik8 ik8Var = new ik8(this, runnable, (byte) 14);
                        zw1Var.F6(ik8Var);
                        cm.g3(ik8Var, 1000L);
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
