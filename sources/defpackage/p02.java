package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p02 extends FrameLayout {
    public final byte a;
    public final s12 b;

    public p02(s12 s12Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s12Var;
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
                s12 s12Var = this.b;
                if (s12Var.O1.getAlpha() > 0.0f) {
                    int top = s12Var.P1.getTop() + s12Var.r3.a;
                    float f = s12Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = s12Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = s12Var.d3 - (f2 + s12Var.c3);
                            s12Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            s12Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new ls1(this, (byte) 4));
                            s12Var.e3.setInterpolator(t43.f);
                            s12Var.e3.setDuration(200L);
                            s12Var.e3.start();
                            s12Var.d3 = 0.0f;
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
                s12 s12Var = this.b;
                g12 g12Var = s12Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
                if (g12Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(rf6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    y32 y32Var = s12Var.y1;
                    if (g12Var == y32Var) {
                        accessibilityNodeInfo.setText(rf6.G(y32Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        c22 c22Var = s12Var.u1;
                        if (g12Var == c22Var) {
                            accessibilityNodeInfo.setText(rf6.G(c22Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                s12 s12Var = this.b;
                if (s12Var.L0 && s12Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), pm.M(36.0f) + (pm.M(80.0f) * Integer.bitCount(s12Var.M0))), 1073741824), i2);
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
