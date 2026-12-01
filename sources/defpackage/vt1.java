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
public final class vt1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final yc2 b;
    public final xt1 c;

    public vt1(xt1 xt1Var, yc2 yc2Var, byte b) {
        this.a = b;
        this.c = xt1Var;
        this.b = yc2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        yc2 yc2Var = this.b;
        float f2 = 0.0f;
        xt1 xt1Var = this.c;
        switch (b) {
            case 0:
                MediaController.z().r0(false);
                yc2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = yc2Var.getPhotoImage();
                float f3 = photoImage.N0;
                ov1 ov1Var = xt1Var.R;
                RectF cameraRect = ov1Var.q3.getCameraRect();
                float width = f3 / cameraRect.width();
                yc2Var.getTransitionParams().y0 = true;
                yc2Var.setAlpha(0.0f);
                yc2Var.setTimeAlpha(0.0f);
                yc2Var.getLocationOnScreen(r11);
                int[] iArr2 = {(int) ((photoImage.L0 - yc2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.M0 + yc2Var.getPaddingTop()) - yc2Var.getTranslationY()) + iArr2[1])};
                au5 cameraContainer = ov1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_Y, iArr2[1] - cameraRect.top);
                View buttonsLayout = ov1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(ov1Var.q3.getPaint(), rn.b, 0), ObjectAnimator.ofFloat(ov1Var.q3.getMuteImageView(), property, 0.0f));
                animatorSet.setInterpolator(q53.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_X, iArr2[0] - cameraRect.left);
                ofFloat4.setInterpolator(q53.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = ov1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 8));
                animatorSet2.start();
                return true;
            default:
                ov1 ov1Var2 = xt1Var.R;
                yc2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                w77 w77Var = yc2Var.getMessageObject().N1;
                if (w77Var != null) {
                    ov1Var2.F6.add(yc2Var);
                    ImageReceiver photoImage2 = yc2Var.getPhotoImage();
                    float f4 = photoImage2.N0;
                    if (w77Var.h) {
                        f = 1.0f;
                    } else {
                        f = w77Var.c / f4;
                    }
                    yc2Var.getTransitionParams().y0 = true;
                    yc2Var.getLocationInWindow(r10);
                    int[] iArr3 = {0, (int) (iArr3[1] - yc2Var.getTranslationY())};
                    if (ov1Var2.a0.a1()) {
                        iArr3[1] = gl.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    pm pmVar = new pm("p1", (byte) 8);
                    wt1 wt1Var = new wt1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(w77Var, pmVar, f, 1.0f), ObjectAnimator.ofFloat(w77Var, new wt1(this, (byte) 1), 0.0f, 1.0f));
                    float f5 = w77Var.a;
                    float f6 = iArr3[0];
                    if (!w77Var.h) {
                        f2 = photoImage2.r();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(w77Var, wt1Var, f5, f6 + f2), animatorSet4);
                    animatorSet3.setInterpolator(q53.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new n81(this, (byte) 10));
                    animatorSet3.start();
                    wt1 wt1Var2 = new wt1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(w77Var, wt1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
