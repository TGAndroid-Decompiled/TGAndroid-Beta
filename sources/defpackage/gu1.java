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
public final class gu1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final yd2 b;
    public final iu1 c;

    public gu1(iu1 iu1Var, yd2 yd2Var, byte b) {
        this.a = b;
        this.c = iu1Var;
        this.b = yd2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        yd2 yd2Var = this.b;
        float f2 = 0.0f;
        iu1 iu1Var = this.c;
        switch (b) {
            case 0:
                MediaController.y().n0(false);
                yd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = yd2Var.getPhotoImage();
                float f3 = photoImage.N0;
                zv1 zv1Var = iu1Var.R;
                RectF cameraRect = zv1Var.r3.getCameraRect();
                float width = f3 / cameraRect.width();
                yd2Var.getTransitionParams().y0 = true;
                yd2Var.setAlpha(0.0f);
                yd2Var.setTimeAlpha(0.0f);
                yd2Var.getLocationOnScreen(r10);
                int[] iArr2 = {(int) ((photoImage.L0 - yd2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.M0 + yd2Var.getPaddingTop()) - yd2Var.getTranslationY()) + iArr2[1])};
                wx5 cameraContainer = zv1Var.r3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_Y, iArr2[1] - cameraRect.top);
                View buttonsLayout = zv1Var.r3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(zv1Var.r3.getPaint(), to.b, 0), ObjectAnimator.ofFloat(zv1Var.r3.getMuteImageView(), property, 0.0f));
                animatorSet.setInterpolator(a73.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_X, iArr2[0] - cameraRect.left);
                ofFloat4.setInterpolator(a73.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = zv1Var.r3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 9));
                animatorSet2.start();
                return true;
            default:
                zv1 zv1Var2 = iu1Var.R;
                yd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                bc7 bc7Var = yd2Var.getMessageObject().N1;
                if (bc7Var != null) {
                    zv1Var2.G6.add(yd2Var);
                    ImageReceiver photoImage2 = yd2Var.getPhotoImage();
                    float f4 = photoImage2.N0;
                    if (bc7Var.h) {
                        f = 1.0f;
                    } else {
                        f = bc7Var.c / f4;
                    }
                    yd2Var.getTransitionParams().y0 = true;
                    yd2Var.getLocationInWindow(r9);
                    int[] iArr3 = {0, (int) (iArr3[1] - yd2Var.getTranslationY())};
                    if (zv1Var2.b0.a1()) {
                        iArr3[1] = bm.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    pn pnVar = new pn("p1", (byte) 8);
                    hu1 hu1Var = new hu1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(bc7Var, pnVar, f, 1.0f), ObjectAnimator.ofFloat(bc7Var, new hu1(this, (byte) 1), 0.0f, 1.0f));
                    float f5 = bc7Var.a;
                    float f6 = iArr3[0];
                    if (!bc7Var.h) {
                        f2 = photoImage2.q();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(bc7Var, hu1Var, f5, f6 + f2), animatorSet4);
                    animatorSet3.setInterpolator(a73.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new l91(this, (byte) 10));
                    animatorSet3.start();
                    hu1 hu1Var2 = new hu1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(bc7Var, hu1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
