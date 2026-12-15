package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class v12 extends FrameLayout {
    public final byte a;
    public final b32 b;

    public v12(b32 b32Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                canvas.save();
                canvas.clipRect(0.0f, this.b.Z2, getMeasuredWidth(), getMeasuredHeight());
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
                b32 b32Var = this.b;
                if (b32Var.L1.getAlpha() > 0.0f) {
                    int top = b32Var.M1.getTop() + b32Var.o3.a;
                    float f = b32Var.a3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = b32Var.b3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = b32Var.a3 - (f2 + b32Var.Z2);
                            b32Var.Z2 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            b32Var.b3 = ofFloat;
                            ofFloat.addUpdateListener(new h02(this, (byte) 2));
                            b32Var.b3.setInterpolator(f73.f);
                            b32Var.b3.setDuration(200L);
                            b32Var.b3.start();
                            b32Var.a3 = 0.0f;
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
                b32 b32Var = this.b;
                p22 p22Var = b32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (p22Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(ki6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    h52 h52Var = b32Var.v1;
                    if (p22Var == h52Var) {
                        accessibilityNodeInfo.setText(ki6.G(h52Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        l32 l32Var = b32Var.r1;
                        if (p22Var == l32Var) {
                            accessibilityNodeInfo.setText(ki6.G(l32Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                b32 b32Var = this.b;
                if (b32Var.I0 && b32Var.J0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), bm.M(36.0f) + (bm.M(80.0f) * Integer.bitCount(b32Var.J0))), 1073741824), i2);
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
                this.b.H1.t();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
