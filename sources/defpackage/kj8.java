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
public final class kj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public kj8(PhotoViewer photoViewer, byte b) {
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
                wf8 wf8Var = photoViewer.D1;
                if (wf8Var != null) {
                    boolean j = wf8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        hxb.s(imageView, jwb.og, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                vj8 vj8Var = photoViewer.M1;
                vj8Var.U0.setTypeface(le8.e(vj8Var.p1).j);
                vj8Var.z0.setVisibility(0);
                vj8Var.w0.setVisibility(0);
                vj8Var.x0.setVisibility(0);
                a58 a58Var = photoViewer.x4;
                a58Var.f = true;
                int childCount = a58Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    a58Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                f36 f36Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                f36Var.b(z);
                f36 f36Var2 = photoViewer.L1;
                if (f36Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    f36Var2.b(z2);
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
                uk8 uk8Var = photoViewer.d;
                if (uk8Var == null || !uk8Var.P()) {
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
                am.f3(new w48(this, (byte) 28));
                return;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    hw1 hw1Var = photoViewer.k4;
                    if (hw1Var == null && (b32Var = photoViewer.b2) != null) {
                        e eVar = b32Var.k1;
                        if (eVar instanceof hw1) {
                            hw1Var = (hw1) eVar;
                        }
                    }
                    if (hw1Var != null) {
                        bk8 bk8Var = new bk8(this, runnable, (byte) 1);
                        hw1Var.A6(bk8Var);
                        am.g3(bk8Var, 1000L);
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
