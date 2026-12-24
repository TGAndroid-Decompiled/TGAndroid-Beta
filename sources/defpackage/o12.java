package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class o12 extends FrameLayout {
    public final byte a;
    public final u22 b;

    public o12(u22 u22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = u22Var;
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
                u22 u22Var = this.b;
                if (u22Var.L1.getAlpha() > 0.0f) {
                    int top = u22Var.M1.getTop() + u22Var.o3.a;
                    float f = u22Var.a3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = u22Var.b3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = u22Var.a3 - (f2 + u22Var.Z2);
                            u22Var.Z2 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            u22Var.b3 = ofFloat;
                            ofFloat.addUpdateListener(new a02(this, (byte) 2));
                            u22Var.b3.setInterpolator(a73.f);
                            u22Var.b3.setDuration(200L);
                            u22Var.b3.start();
                            u22Var.a3 = 0.0f;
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
                u22 u22Var = this.b;
                i22 i22Var = u22Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
                if (i22Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(wi6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    b52 b52Var = u22Var.v1;
                    if (i22Var == b52Var) {
                        accessibilityNodeInfo.setText(wi6.G(b52Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        e32 e32Var = u22Var.r1;
                        if (i22Var == e32Var) {
                            accessibilityNodeInfo.setText(wi6.G(e32Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                u22 u22Var = this.b;
                if (u22Var.I0 && u22Var.J0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), bm.M(36.0f) + (bm.M(80.0f) * Integer.bitCount(u22Var.J0))), 1073741824), i2);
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
