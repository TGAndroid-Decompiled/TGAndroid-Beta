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
public final class ou1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final td2 b;
    public final qu1 c;

    public ou1(qu1 qu1Var, td2 td2Var, byte b) {
        this.a = b;
        this.c = qu1Var;
        this.b = td2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        td2 td2Var = this.b;
        float f2 = 0.0f;
        qu1 qu1Var = this.c;
        switch (b) {
            case 0:
                MediaController.y().o0(false);
                td2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = td2Var.getPhotoImage();
                float f3 = photoImage.N0;
                hw1 hw1Var = qu1Var.R;
                RectF cameraRect = hw1Var.q3.getCameraRect();
                float width = f3 / cameraRect.width();
                td2Var.getTransitionParams().y0 = true;
                td2Var.setAlpha(0.0f);
                td2Var.setTimeAlpha(0.0f);
                td2Var.getLocationOnScreen(r10);
                int[] iArr2 = {(int) ((photoImage.L0 - td2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.M0 + td2Var.getPaddingTop()) - td2Var.getTranslationY()) + iArr2[1])};
                kw5 cameraContainer = hw1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_Y, iArr2[1] - cameraRect.top);
                View buttonsLayout = hw1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(hw1Var.q3.getPaint(), so.b, 0), ObjectAnimator.ofFloat(hw1Var.q3.getMuteImageView(), property, 0.0f));
                animatorSet.setInterpolator(r63.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_X, iArr2[0] - cameraRect.left);
                ofFloat4.setInterpolator(r63.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = hw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 9));
                animatorSet2.start();
                return true;
            default:
                hw1 hw1Var2 = qu1Var.R;
                td2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                y97 y97Var = td2Var.getMessageObject().N1;
                if (y97Var != null) {
                    hw1Var2.F6.add(td2Var);
                    ImageReceiver photoImage2 = td2Var.getPhotoImage();
                    float f4 = photoImage2.N0;
                    if (y97Var.h) {
                        f = 1.0f;
                    } else {
                        f = y97Var.c / f4;
                    }
                    td2Var.getTransitionParams().y0 = true;
                    td2Var.getLocationInWindow(r9);
                    int[] iArr3 = {0, (int) (iArr3[1] - td2Var.getTranslationY())};
                    if (hw1Var2.a0.Z0()) {
                        iArr3[1] = am.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    on onVar = new on("p1", (byte) 8);
                    pu1 pu1Var = new pu1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(y97Var, onVar, f, 1.0f), ObjectAnimator.ofFloat(y97Var, new pu1(this, (byte) 1), 0.0f, 1.0f));
                    float f5 = y97Var.a;
                    float f6 = iArr3[0];
                    if (!y97Var.h) {
                        f2 = photoImage2.r();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(y97Var, pu1Var, f5, f6 + f2), animatorSet4);
                    animatorSet3.setInterpolator(r63.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new l91(this, (byte) 10));
                    animatorSet3.start();
                    pu1 pu1Var2 = new pu1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(y97Var, pu1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
