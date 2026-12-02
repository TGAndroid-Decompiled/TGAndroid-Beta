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
public final class iu1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ld2 b;
    public final ku1 c;

    public iu1(ku1 ku1Var, ld2 ld2Var, byte b) {
        this.a = b;
        this.c = ku1Var;
        this.b = ld2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        ld2 ld2Var = this.b;
        float f2 = 0.0f;
        ku1 ku1Var = this.c;
        switch (b) {
            case 0:
                MediaController.y().q0(false);
                ld2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = ld2Var.getPhotoImage();
                float f3 = photoImage.N0;
                bw1 bw1Var = ku1Var.R;
                RectF cameraRect = bw1Var.q3.getCameraRect();
                float width = f3 / cameraRect.width();
                ld2Var.getTransitionParams().y0 = true;
                ld2Var.setAlpha(0.0f);
                ld2Var.setTimeAlpha(0.0f);
                ld2Var.getLocationOnScreen(r11);
                int[] iArr2 = {(int) ((photoImage.L0 - ld2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.M0 + ld2Var.getPaddingTop()) - ld2Var.getTranslationY()) + iArr2[1])};
                uu5 cameraContainer = bw1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_Y, iArr2[1] - cameraRect.top);
                View buttonsLayout = bw1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(bw1Var.q3.getPaint(), fo.b, 0), ObjectAnimator.ofFloat(bw1Var.q3.getMuteImageView(), property, 0.0f));
                animatorSet.setInterpolator(j63.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_X, iArr2[0] - cameraRect.left);
                ofFloat4.setInterpolator(j63.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = bw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 8));
                animatorSet2.start();
                return true;
            default:
                bw1 bw1Var2 = ku1Var.R;
                ld2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                p87 p87Var = ld2Var.getMessageObject().N1;
                if (p87Var != null) {
                    bw1Var2.F6.add(ld2Var);
                    ImageReceiver photoImage2 = ld2Var.getPhotoImage();
                    float f4 = photoImage2.N0;
                    if (p87Var.h) {
                        f = 1.0f;
                    } else {
                        f = p87Var.c / f4;
                    }
                    ld2Var.getTransitionParams().y0 = true;
                    ld2Var.getLocationInWindow(r10);
                    int[] iArr3 = {0, (int) (iArr3[1] - ld2Var.getTranslationY())};
                    if (bw1Var2.a0.a1()) {
                        iArr3[1] = ol.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    cn cnVar = new cn("p1", (byte) 8);
                    ju1 ju1Var = new ju1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(p87Var, cnVar, f, 1.0f), ObjectAnimator.ofFloat(p87Var, new ju1(this, (byte) 1), 0.0f, 1.0f));
                    float f5 = p87Var.a;
                    float f6 = iArr3[0];
                    if (!p87Var.h) {
                        f2 = photoImage2.r();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(p87Var, ju1Var, f5, f6 + f2), animatorSet4);
                    animatorSet3.setInterpolator(j63.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new z81(this, (byte) 10));
                    animatorSet3.start();
                    ju1 ju1Var2 = new ju1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(p87Var, ju1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
