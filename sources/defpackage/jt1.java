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
public final class jt1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final fc2 b;
    public final lt1 c;

    public jt1(lt1 lt1Var, fc2 fc2Var, byte b) {
        this.a = b;
        this.c = lt1Var;
        this.b = fc2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        fc2 fc2Var = this.b;
        float f2 = 0.0f;
        lt1 lt1Var = this.c;
        switch (b) {
            case 0:
                MediaController.z().r0(false);
                fc2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = fc2Var.getPhotoImage();
                float f3 = photoImage.N0;
                cv1 cv1Var = lt1Var.R;
                RectF cameraRect = cv1Var.q3.getCameraRect();
                float width = f3 / cameraRect.width();
                fc2Var.getTransitionParams().y0 = true;
                fc2Var.setAlpha(0.0f);
                fc2Var.setTimeAlpha(0.0f);
                fc2Var.getLocationOnScreen(r11);
                int[] iArr2 = {(int) ((photoImage.L0 - fc2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.M0 + fc2Var.getPaddingTop()) - fc2Var.getTranslationY()) + iArr2[1])};
                ct5 cameraContainer = cv1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_Y, iArr2[1] - cameraRect.top);
                View buttonsLayout = cv1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(cv1Var.q3.getPaint(), sn.b, 0), ObjectAnimator.ofFloat(cv1Var.q3.getMuteImageView(), property, 0.0f));
                animatorSet.setInterpolator(v43.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_X, iArr2[0] - cameraRect.left);
                ofFloat4.setInterpolator(v43.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = cv1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 8));
                animatorSet2.start();
                return true;
            default:
                cv1 cv1Var2 = lt1Var.R;
                fc2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                w67 w67Var = fc2Var.getMessageObject().N1;
                if (w67Var != null) {
                    cv1Var2.F6.add(fc2Var);
                    ImageReceiver photoImage2 = fc2Var.getPhotoImage();
                    float f4 = photoImage2.N0;
                    if (w67Var.h) {
                        f = 1.0f;
                    } else {
                        f = w67Var.c / f4;
                    }
                    fc2Var.getTransitionParams().y0 = true;
                    fc2Var.getLocationInWindow(r10);
                    int[] iArr3 = {0, (int) (iArr3[1] - fc2Var.getTranslationY())};
                    if (cv1Var2.a0.a1()) {
                        iArr3[1] = hl.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    qm qmVar = new qm("p1", (byte) 8);
                    kt1 kt1Var = new kt1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(w67Var, qmVar, f, 1.0f), ObjectAnimator.ofFloat(w67Var, new kt1(this, (byte) 1), 0.0f, 1.0f));
                    float f5 = w67Var.a;
                    float f6 = iArr3[0];
                    if (!w67Var.h) {
                        f2 = photoImage2.r();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(w67Var, kt1Var, f5, f6 + f2), animatorSet4);
                    animatorSet3.setInterpolator(v43.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new lb1(this, (byte) 8));
                    animatorSet3.start();
                    kt1 kt1Var2 = new kt1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(w67Var, kt1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
