package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;
public final class ju1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final pd2 b;
    public final lu1 c;

    public ju1(lu1 lu1Var, pd2 pd2Var, byte b) {
        this.a = b;
        this.c = lu1Var;
        this.b = pd2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        pd2 pd2Var = this.b;
        float f2 = 0.0f;
        lu1 lu1Var = this.c;
        switch (b) {
            case 0:
                MediaController.x().n0(false);
                pd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = pd2Var.getPhotoImage();
                float f3 = photoImage.Q0;
                yv1 yv1Var = lu1Var.U;
                RectF cameraRect = yv1Var.u3.getCameraRect();
                final float width = f3 / cameraRect.width();
                pd2Var.getTransitionParams().y0 = true;
                pd2Var.setAlpha(0.0f);
                pd2Var.setTimeAlpha(0.0f);
                pd2Var.getLocationOnScreen(r11);
                int[] iArr2 = {(int) ((photoImage.O0 - pd2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.P0 + pd2Var.getPaddingTop()) - pd2Var.getTranslationY()) + iArr2[1])};
                final ay5 cameraContainer = yv1Var.u3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet = new AnimatorSet();
                float centerX = cameraRect.centerX();
                float centerY = cameraRect.centerY();
                float f4 = (f3 / 2.0f) + iArr2[0];
                float f5 = (photoImage.R0 / 2.0f) + iArr2[1];
                float translationX = cameraContainer.getTranslationX() + (centerX - iArr[0]);
                float translationY = cameraContainer.getTranslationY() + (centerY - iArr[1]);
                cameraContainer.setOutlineProvider(new iu1(translationX, cameraRect.width() / 2.0f, translationY));
                AnimatorSet animatorSet2 = new AnimatorSet();
                View buttonsLayout = yv1Var.u3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(yv1Var.u3.getPaint(), fp.b, 0), ObjectAnimator.ofFloat(yv1Var.u3.getMuteImageView(), property, 0.0f));
                animatorSet2.setDuration(200L);
                animatorSet2.setInterpolator(i63.h);
                final float f6 = f4 - centerX;
                final float f7 = f5 - centerY;
                cameraContainer.setPivotX(translationX);
                cameraContainer.setPivotY(translationY);
                final float translationX2 = cameraContainer.getTranslationX();
                final float translationY2 = cameraContainer.getTranslationY();
                float max = Math.max(1.0f, (float) Math.hypot(f6, f7));
                final float f8 = 0.35f * f6;
                final float min = Math.min(0.0f, f7) - (0.14f * max);
                final float f9 = max / 0.3f;
                final float translationZ = cameraContainer.getTranslationZ();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setDuration(640L);
                ofFloat.setInterpolator(new LinearInterpolator());
                final float[] fArr = {-1.0f};
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float d;
                        float f10;
                        float f11;
                        float animatedFraction = (valueAnimator.getAnimatedFraction() * 640.0f) / 1000.0f;
                        if (valueAnimator.getAnimatedFraction() >= 1.0f) {
                            d = 1.0f;
                        } else {
                            d = hff.d(animatedFraction, 0.5f, 0.74f);
                        }
                        float f12 = 2.0f * d * (1.0f - d);
                        float f13 = d * d;
                        float f14 = (f6 * f13) + (f8 * f12);
                        float f15 = (f13 * f7) + (f12 * min);
                        float[] fArr2 = fArr;
                        float f16 = fArr2[0];
                        if (f16 >= 0.0f && animatedFraction > f16) {
                            float f17 = animatedFraction - f16;
                            f10 = (f14 - fArr2[1]) / f17;
                            f11 = (f15 - fArr2[2]) / f17;
                        } else {
                            f10 = 0.0f;
                            f11 = 0.0f;
                        }
                        fArr2[0] = animatedFraction;
                        fArr2[1] = f14;
                        fArr2[2] = f15;
                        double d2 = f10;
                        double d3 = f11;
                        float hypot = (float) Math.hypot(d2, d3);
                        float f18 = f9;
                        float min2 = Math.min(hypot / f18, 1.0f);
                        float z = sh4.z(width, 1.0f, d, 1.0f);
                        float f19 = (min2 * 0.1f) + 1.0f;
                        double atan2 = (float) Math.atan2(d3, d2);
                        float cos = (float) (Math.cos(atan2) * Math.cos(atan2));
                        float f20 = 1.0f - cos;
                        float f21 = (f20 / f19) + (f19 * cos);
                        float f22 = (cos / f19) + (f20 * f19);
                        float max2 = Math.max(-1.0f, Math.min(1.0f, f10 / f18)) * 0.12f;
                        float f23 = translationX2 + f14;
                        ay5 ay5Var = cameraContainer;
                        ay5Var.setTranslationX(f23);
                        ay5Var.setTranslationY(translationY2 + f15);
                        int i = (hypot > 0.0f ? 1 : (hypot == 0.0f ? 0 : -1));
                        if (i <= 0) {
                            f21 = 1.0f;
                        }
                        ay5Var.setScaleX(f21 * z);
                        if (i <= 0) {
                            f22 = 1.0f;
                        }
                        ay5Var.setScaleY(z * f22);
                        ay5Var.setRotation((float) Math.toDegrees(max2));
                        ay5Var.setTranslationZ((nm.M(14.0f) * ((float) Math.sin(Math.max(0.0f, Math.min(1.0f, d)) * 3.141592653589793d))) + translationZ);
                    }
                });
                animatorSet.playTogether(ofFloat, animatorSet2);
                s sVar = yv1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(true);
                }
                animatorSet.addListener(new u5(this, cameraContainer, (byte) 9));
                animatorSet.start();
                return true;
            default:
                yv1 yv1Var2 = lu1Var.U;
                pd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                yb7 yb7Var = pd2Var.getMessageObject().N1;
                if (yb7Var != null) {
                    yv1Var2.K6.add(pd2Var);
                    ImageReceiver photoImage2 = pd2Var.getPhotoImage();
                    float f10 = photoImage2.Q0;
                    if (yb7Var.h) {
                        f = 1.0f;
                    } else {
                        f = yb7Var.c / f10;
                    }
                    pd2Var.getTransitionParams().y0 = true;
                    pd2Var.getLocationInWindow(r10);
                    int[] iArr3 = {0, (int) (iArr3[1] - pd2Var.getTranslationY())};
                    if (yv1Var2.e0.g1()) {
                        iArr3[1] = nm.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    bo boVar = new bo("p1", (byte) 8);
                    ku1 ku1Var = new ku1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(yb7Var, boVar, f, 1.0f), ObjectAnimator.ofFloat(yb7Var, new ku1(this, (byte) 1), 0.0f, 1.0f));
                    float f11 = yb7Var.a;
                    float f12 = iArr3[0];
                    if (!yb7Var.h) {
                        f2 = photoImage2.q();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(yb7Var, ku1Var, f11, f12 + f2), animatorSet4);
                    animatorSet3.setInterpolator(i63.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new sz0(this, (byte) 11));
                    animatorSet3.start();
                    ku1 ku1Var2 = new ku1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(yb7Var, ku1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
