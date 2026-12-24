package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class u32 extends FrameLayout {
    public final byte a;
    public final a52 b;

    public u32(a52 a52Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = a52Var;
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
                a52 a52Var = this.b;
                if (a52Var.O1.getAlpha() > 0.0f) {
                    int top = a52Var.P1.getTop() + a52Var.r3.a;
                    float f = a52Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = a52Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = a52Var.d3 - (f2 + a52Var.c3);
                            a52Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            a52Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new cv1(this, (byte) 4));
                            a52Var.e3.setInterpolator(m93.f);
                            a52Var.e3.setDuration(200L);
                            a52Var.e3.start();
                            a52Var.d3 = 0.0f;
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
                a52 a52Var = this.b;
                o42 o42Var = a52Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
                if (o42Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(xo6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    g72 g72Var = a52Var.y1;
                    if (o42Var == g72Var) {
                        accessibilityNodeInfo.setText(xo6.G(g72Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        k52 k52Var = a52Var.u1;
                        if (o42Var == k52Var) {
                            accessibilityNodeInfo.setText(xo6.G(k52Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                a52 a52Var = this.b;
                if (a52Var.L0 && a52Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), cn.M(36.0f) + (cn.M(80.0f) * Integer.bitCount(a52Var.M0))), 1073741824), i2);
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
