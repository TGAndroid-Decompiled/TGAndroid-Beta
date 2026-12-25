package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class cs8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final PhotoViewer c;

    public cs8(PhotoViewer photoViewer, boolean z, byte b) {
        this.a = b;
        this.c = photoViewer;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 1:
                if (animator.equals(photoViewer.x)) {
                    photoViewer.x = null;
                    return;
                }
                return;
            case 2:
                if (animator.equals(photoViewer.P)) {
                    photoViewer.P = null;
                    return;
                }
                return;
            case 3:
                photoViewer.e8 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        boolean z = this.b;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    photoViewer.l3.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (animator.equals(photoViewer.x)) {
                    if (!z) {
                        photoViewer.b1.setVisibility(4);
                    }
                    photoViewer.x = null;
                    return;
                }
                return;
            case 2:
                if (animator.equals(photoViewer.P)) {
                    if (!z) {
                        photoViewer.J.setVisibility(4);
                        if (photoViewer.m0.getTag() != null) {
                            photoViewer.m0.setVisibility(4);
                        }
                        if (photoViewer.U1.getTag() != null) {
                            photoViewer.U1.setVisibility(4);
                        }
                    }
                    photoViewer.P = null;
                    return;
                }
                return;
            default:
                if (animator.equals(photoViewer.e8)) {
                    photoViewer.e8 = new AnimatorSet();
                    if (z) {
                        photoViewer.Y7.setVisibility(0);
                        photoViewer.Z7.setVisibility(0);
                        AnimatorSet animatorSet = photoViewer.e8;
                        et8 et8Var = photoViewer.Y7;
                        Property property = View.TRANSLATION_Y;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(et8Var, property, 0.0f), ObjectAnimator.ofFloat(photoViewer.Z7, property, 0.0f));
                    } else {
                        if (photoViewer.U4) {
                            photoViewer.n0.setVisibility(8);
                            photoViewer.n0.setAlpha(0.0f);
                            View view = photoViewer.n0;
                            if (photoViewer.g2 == 11) {
                                i = -16777216;
                            } else {
                                i = 2130706432;
                            }
                            view.setBackgroundColor(i);
                        }
                        photoViewer.Y7.setVisibility(4);
                        photoViewer.Z7.setVisibility(4);
                        AnimatorSet animatorSet2 = photoViewer.e8;
                        hr0 hr0Var = photoViewer.T0;
                        Property property2 = View.TRANSLATION_Y;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hr0Var, property2, 0.0f), ObjectAnimator.ofFloat(photoViewer.T0, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(photoViewer.W0, property2, 0.0f));
                    }
                    photoViewer.e8.addListener(new a58(this, (byte) 21));
                    photoViewer.e8.setDuration(200L);
                    photoViewer.e8.setInterpolator(cn.F);
                    photoViewer.e8.start();
                    return;
                }
                return;
        }
    }
}
