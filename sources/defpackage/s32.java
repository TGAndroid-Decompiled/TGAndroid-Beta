package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class s32 extends FrameLayout {
    public final byte a;
    public final y42 b;

    public s32(y42 y42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = y42Var;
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
                y42 y42Var = this.b;
                if (y42Var.O1.getAlpha() > 0.0f) {
                    int top = y42Var.P1.getTop() + y42Var.r3.a;
                    float f = y42Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = y42Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = y42Var.d3 - (f2 + y42Var.c3);
                            y42Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            y42Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new av1(this, (byte) 4));
                            y42Var.e3.setInterpolator(k93.f);
                            y42Var.e3.setDuration(200L);
                            y42Var.e3.start();
                            y42Var.d3 = 0.0f;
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
                y42 y42Var = this.b;
                m42 m42Var = y42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
                if (m42Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(uo6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    e72 e72Var = y42Var.y1;
                    if (m42Var == e72Var) {
                        accessibilityNodeInfo.setText(uo6.G(e72Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        i52 i52Var = y42Var.u1;
                        if (m42Var == i52Var) {
                            accessibilityNodeInfo.setText(uo6.G(i52Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                y42 y42Var = this.b;
                if (y42Var.L0 && y42Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), cn.M(36.0f) + (cn.M(80.0f) * Integer.bitCount(y42Var.M0))), 1073741824), i2);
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
