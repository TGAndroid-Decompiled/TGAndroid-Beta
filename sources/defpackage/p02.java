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
                s12 s12Var = this.b;
                p02 p02Var = s12Var.A2;
                if (s12Var.z2.getAlpha() > 0.0f) {
                    float f = s12Var.T3;
                    if (f != 0.0f && f != p02Var.getTop() + s12Var.T3) {
                        ValueAnimator valueAnimator = s12Var.U3;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        float top = s12Var.T3 - (p02Var.getTop() + s12Var.S3);
                        s12Var.S3 = top;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                        s12Var.U3 = ofFloat;
                        ofFloat.addUpdateListener(new dz1(this, (byte) 2));
                        s12Var.U3.setInterpolator(t43.f);
                        s12Var.U3.setDuration(200L);
                        s12Var.U3.start();
                        s12Var.T3 = 0.0f;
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
                s12 s12Var = this.b;
                k12 k12Var = s12Var.v2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                if (k12Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(sc6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    z32 z32Var = s12Var.j2;
                    if (k12Var == z32Var) {
                        accessibilityNodeInfo.setText(sc6.G(z32Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        c22 c22Var = s12Var.f2;
                        if (k12Var == c22Var) {
                            accessibilityNodeInfo.setText(sc6.G(c22Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                s12 s12Var = this.b;
                if (s12Var.B1 && s12Var.C1 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), gl.M(36.0f) + (gl.M(80.0f) * Integer.bitCount(s12Var.C1))), 1073741824), i2);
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
                s12 s12Var = this.b;
                s12Var.L1(0);
                s12Var.b.invalidate();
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
