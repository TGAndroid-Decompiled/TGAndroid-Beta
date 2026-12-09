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
public final class tj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public tj8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        boolean z2;
        f32 f32Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                eg8 eg8Var = photoViewer.D1;
                if (eg8Var != null) {
                    boolean j = eg8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        lxb.s(imageView, nwb.og, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                ek8 ek8Var = photoViewer.M1;
                ek8Var.U0.setTypeface(ue8.e(ek8Var.p1).j);
                ek8Var.z0.setVisibility(0);
                ek8Var.w0.setVisibility(0);
                ek8Var.x0.setVisibility(0);
                l58 l58Var = photoViewer.x4;
                l58Var.f = true;
                int childCount = l58Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    l58Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                h36 h36Var = photoViewer.d0().M;
                if (photoViewer.t4 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                h36Var.b(z);
                h36 h36Var2 = photoViewer.L1;
                if (h36Var2 != null) {
                    if (photoViewer.t4 != 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h36Var2.b(z2);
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
                dl8 dl8Var = photoViewer.d;
                if (dl8Var == null || !dl8Var.P()) {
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
                bm.f3(new mk8(this, (byte) 0));
                return;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    kw1 kw1Var = photoViewer.k4;
                    if (kw1Var == null && (f32Var = photoViewer.b2) != null) {
                        e eVar = f32Var.k1;
                        if (eVar instanceof kw1) {
                            kw1Var = (kw1) eVar;
                        }
                    }
                    if (kw1Var != null) {
                        kk8 kk8Var = new kk8(this, runnable, (byte) 1);
                        kw1Var.z6(kk8Var);
                        bm.g3(kk8Var, 1000L);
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
