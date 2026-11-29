package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l12 extends FrameLayout {
    public final byte a;
    public final o22 b;

    public l12(o22 o22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = o22Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                canvas.save();
                canvas.clipRect(0.0f, this.b.S3, getMeasuredWidth(), getMeasuredHeight());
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
            case 2:
                o22 o22Var = this.b;
                l12 l12Var = o22Var.A2;
                if (o22Var.z2.getAlpha() > 0.0f) {
                    float f = o22Var.T3;
                    if (f != 0.0f && f != l12Var.getTop() + o22Var.T3) {
                        ValueAnimator valueAnimator = o22Var.U3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float top = o22Var.T3 - (l12Var.getTop() + o22Var.S3);
                        o22Var.S3 = top;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                        o22Var.U3 = ofFloat;
                        ofFloat.addUpdateListener(new ft1(this, (byte) 3));
                        o22Var.U3.setInterpolator(r53.f);
                        o22Var.U3.setDuration(200L);
                        o22Var.U3.start();
                        o22Var.T3 = 0.0f;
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
            case 3:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                o22 o22Var = this.b;
                g22 g22Var = o22Var.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                if (g22Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(nd6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    v42 v42Var = o22Var.j2;
                    if (g22Var == v42Var) {
                        accessibilityNodeInfo.setText(nd6.G(v42Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        y22 y22Var = o22Var.f2;
                        if (g22Var == y22Var) {
                            accessibilityNodeInfo.setText(nd6.G(y22Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (this.b.f3.getVisibility() != 0) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                o22 o22Var = this.b;
                if (o22Var.B1 && o22Var.C1 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), hm.L(36.0f) + (hm.L(80.0f) * Integer.bitCount(o22Var.C1))), 1073741824), i2);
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
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                if (this.b.f3.getVisibility() != 0) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                o22 o22Var = this.b;
                o22Var.L1(0);
                o22Var.b.invalidate();
                return;
            case 1:
            default:
                super.setAlpha(f);
                return;
            case 2:
                super.setAlpha(f);
                invalidate();
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 1:
                super.setTranslationY(f);
                this.b.v2.l();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
