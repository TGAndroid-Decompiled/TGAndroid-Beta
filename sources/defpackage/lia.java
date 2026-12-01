package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class lia extends FrameLayout {
    public final byte a;
    public final ija b;

    public lia(ija ijaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ijaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                ija ijaVar = this.b;
                ul0 ul0Var = ijaVar.N2;
                ul0Var.setBounds(0, (int) ijaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                ul0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, ijaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
            case 0:
                ija ijaVar = this.b;
                lia liaVar = ijaVar.i1;
                float f = ijaVar.m2;
                if (f != 0.0f && f != liaVar.getTop() + ijaVar.m2) {
                    ValueAnimator valueAnimator = ijaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = ijaVar.m2 - (liaVar.getTop() + ijaVar.l2);
                    ijaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    ijaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new w79(this, (byte) 29));
                    ijaVar.n2.setInterpolator(q53.f);
                    ijaVar.n2.setDuration(200L);
                    ijaVar.n2.start();
                    ijaVar.m2 = 0.0f;
                }
                ijaVar.J1[1].setTranslationY((-(liaVar.getMeasuredHeight() - gl.M(48.0f))) + ijaVar.l2 + ijaVar.k2 + ((1.0f - getAlpha()) * (liaVar.getMeasuredHeight() - gl.M(48.0f))));
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(ve6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                if (i != 0) {
                    this.b.J1[1].setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
