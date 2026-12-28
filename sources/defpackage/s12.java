package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class s12 extends FrameLayout {
    public final byte a;
    public final v22 b;

    public s12(v22 v22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = v22Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                canvas.save();
                canvas.clipRect(0.0f, this.b.c3, getMeasuredWidth(), getMeasuredHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                v22 v22Var = this.b;
                if (v22Var.O1.getAlpha() > 0.0f) {
                    int top = v22Var.P1.getTop() + v22Var.r3.a;
                    float f = v22Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = v22Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = v22Var.d3 - (f2 + v22Var.c3);
                            v22Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            v22Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new ht1(this, (byte) 4));
                            v22Var.e3.setInterpolator(h63.f);
                            v22Var.e3.setDuration(200L);
                            v22Var.e3.start();
                            v22Var.d3 = 0.0f;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                v22 v22Var = this.b;
                j22 j22Var = v22Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
                if (j22Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(ki6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    b52 b52Var = v22Var.y1;
                    if (j22Var == b52Var) {
                        accessibilityNodeInfo.setText(ki6.G(b52Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        f32 f32Var = v22Var.u1;
                        if (j22Var == f32Var) {
                            accessibilityNodeInfo.setText(ki6.G(f32Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
                        }
                    }
                }
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                v22 v22Var = this.b;
                if (v22Var.L0 && v22Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), nm.M(36.0f) + (nm.M(80.0f) * Integer.bitCount(v22Var.M0))), 1073741824), i2);
                    return;
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 1:
                super.setAlpha(f);
                invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationY(f);
                this.b.K1.t();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
