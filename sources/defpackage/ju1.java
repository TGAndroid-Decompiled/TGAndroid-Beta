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
public final class ju1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final md2 b;
    public final lu1 c;

    public ju1(lu1 lu1Var, md2 md2Var, byte b) {
        this.a = b;
        this.c = lu1Var;
        this.b = md2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        md2 md2Var = this.b;
        float f2 = 0.0f;
        lu1 lu1Var = this.c;
        switch (b) {
            case 0:
                MediaController.z().r0(false);
                md2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = md2Var.getPhotoImage();
                float f3 = photoImage.N0;
                cw1 cw1Var = lu1Var.R;
                RectF cameraRect = cw1Var.q3.getCameraRect();
                float width = f3 / cameraRect.width();
                md2Var.getTransitionParams().y0 = true;
                md2Var.setAlpha(0.0f);
                md2Var.setTimeAlpha(0.0f);
                md2Var.getLocationOnScreen(r11);
                int[] iArr2 = {(int) ((photoImage.L0 - md2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.M0 + md2Var.getPaddingTop()) - md2Var.getTranslationY()) + iArr2[1])};
                vu5 cameraContainer = cw1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_Y, iArr2[1] - cameraRect.top);
                View buttonsLayout = cw1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(cw1Var.q3.getPaint(), go.b, 0), ObjectAnimator.ofFloat(cw1Var.q3.getMuteImageView(), property, 0.0f));
                animatorSet.setInterpolator(k63.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, View.TRANSLATION_X, iArr2[0] - cameraRect.left);
                ofFloat4.setInterpolator(k63.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = cw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 8));
                animatorSet2.start();
                return true;
            default:
                cw1 cw1Var2 = lu1Var.R;
                md2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                q87 q87Var = md2Var.getMessageObject().N1;
                if (q87Var != null) {
                    cw1Var2.F6.add(md2Var);
                    ImageReceiver photoImage2 = md2Var.getPhotoImage();
                    float f4 = photoImage2.N0;
                    if (q87Var.h) {
                        f = 1.0f;
                    } else {
                        f = q87Var.c / f4;
                    }
                    md2Var.getTransitionParams().y0 = true;
                    md2Var.getLocationInWindow(r10);
                    int[] iArr3 = {0, (int) (iArr3[1] - md2Var.getTranslationY())};
                    if (cw1Var2.a0.Z0()) {
                        iArr3[1] = pl.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    dn dnVar = new dn("p1", (byte) 8);
                    ku1 ku1Var = new ku1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(q87Var, dnVar, f, 1.0f), ObjectAnimator.ofFloat(q87Var, new ku1(this, (byte) 1), 0.0f, 1.0f));
                    float f5 = q87Var.a;
                    float f6 = iArr3[0];
                    if (!q87Var.h) {
                        f2 = photoImage2.r();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(q87Var, ku1Var, f5, f6 + f2), animatorSet4);
                    animatorSet3.setInterpolator(k63.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new a91(this, (byte) 10));
                    animatorSet3.start();
                    ku1 ku1Var2 = new ku1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(q87Var, ku1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
