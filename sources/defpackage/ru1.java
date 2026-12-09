package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class ru1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final vd2 b;
    public final tu1 c;

    public ru1(tu1 tu1Var, vd2 vd2Var, byte b) {
        this.a = b;
        this.c = tu1Var;
        this.b = vd2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        vd2 vd2Var = this.b;
        float f2 = 0.0f;
        tu1 tu1Var = this.c;
        switch (b) {
            case 0:
                MediaController.z().r0(false);
                vd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = vd2Var.getPhotoImage();
                float f3 = photoImage.N0;
                kw1 kw1Var = tu1Var.R;
                RectF cameraRect = kw1Var.q3.getCameraRect();
                float width = f3 / cameraRect.width();
                vd2Var.getTransitionParams().y0 = true;
                vd2Var.setAlpha(0.0f);
                vd2Var.setTimeAlpha(0.0f);
                vd2Var.getLocationOnScreen(r10);
                int[] iArr2 = {(int) ((photoImage.L0 - vd2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.M0 + vd2Var.getPaddingTop()) - vd2Var.getTranslationY()) + iArr2[1])};
                mw5 cameraContainer = kw1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_Y, iArr2[1] - cameraRect.top);
                View buttonsLayout = kw1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(kw1Var.q3.getPaint(), so.b, 0), ObjectAnimator.ofFloat(kw1Var.q3.getMuteImageView(), property, 0.0f));
                animatorSet.setInterpolator(t63.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_X, iArr2[0] - cameraRect.left);
                ofFloat4.setInterpolator(t63.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = kw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 9));
                animatorSet2.start();
                return true;
            default:
                kw1 kw1Var2 = tu1Var.R;
                vd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                la7 la7Var = vd2Var.getMessageObject().N1;
                if (la7Var != null) {
                    kw1Var2.F6.add(vd2Var);
                    ImageReceiver photoImage2 = vd2Var.getPhotoImage();
                    float f4 = photoImage2.N0;
                    if (la7Var.h) {
                        f = 1.0f;
                    } else {
                        f = la7Var.c / f4;
                    }
                    vd2Var.getTransitionParams().y0 = true;
                    vd2Var.getLocationInWindow(r9);
                    int[] iArr3 = {0, (int) (iArr3[1] - vd2Var.getTranslationY())};
                    if (kw1Var2.a0.Z0()) {
                        iArr3[1] = bm.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    pn pnVar = new pn("p1", (byte) 8);
                    su1 su1Var = new su1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(la7Var, pnVar, f, 1.0f), ObjectAnimator.ofFloat(la7Var, new su1(this, (byte) 1), 0.0f, 1.0f));
                    float f5 = la7Var.a;
                    float f6 = iArr3[0];
                    if (!la7Var.h) {
                        f2 = photoImage2.r();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(la7Var, su1Var, f5, f6 + f2), animatorSet4);
                    animatorSet3.setInterpolator(t63.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new l91(this, (byte) 10));
                    animatorSet3.start();
                    su1 su1Var2 = new su1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(la7Var, su1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
