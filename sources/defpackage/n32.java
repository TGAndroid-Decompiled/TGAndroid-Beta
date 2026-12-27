package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class n32 extends FrameLayout {
    public final byte a;
    public final t42 b;

    public n32(t42 t42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t42Var;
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
                t42 t42Var = this.b;
                if (t42Var.O1.getAlpha() > 0.0f) {
                    int top = t42Var.P1.getTop() + t42Var.r3.a;
                    float f = t42Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = t42Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = t42Var.d3 - (f2 + t42Var.c3);
                            t42Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            t42Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new vu1(this, (byte) 4));
                            t42Var.e3.setInterpolator(d93.f);
                            t42Var.e3.setDuration(200L);
                            t42Var.e3.start();
                            t42Var.d3 = 0.0f;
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
                t42 t42Var = this.b;
                h42 h42Var = t42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
                if (h42Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(qo6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    z62 z62Var = t42Var.y1;
                    if (h42Var == z62Var) {
                        accessibilityNodeInfo.setText(qo6.G(z62Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        d52 d52Var = t42Var.u1;
                        if (h42Var == d52Var) {
                            accessibilityNodeInfo.setText(qo6.G(d52Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                t42 t42Var = this.b;
                if (t42Var.L0 && t42Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), an.M(36.0f) + (an.M(80.0f) * Integer.bitCount(t42Var.M0))), 1073741824), i2);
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
