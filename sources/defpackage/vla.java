package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class vla extends FrameLayout {
    public final byte a;
    public final rma b;

    public vla(rma rmaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = rmaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                rma rmaVar = this.b;
                in0 in0Var = rmaVar.Q2;
                in0Var.setBounds(0, (int) rmaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                in0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, rmaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                rma rmaVar = this.b;
                vla vlaVar = rmaVar.l1;
                float f = rmaVar.p2;
                if (f != 0.0f && f != vlaVar.getTop() + rmaVar.p2) {
                    ValueAnimator valueAnimator = rmaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = rmaVar.p2 - (vlaVar.getTop() + rmaVar.o2);
                    rmaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    rmaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new k6a(this, (byte) 9));
                    rmaVar.q2.setInterpolator(h63.f);
                    rmaVar.q2.setDuration(200L);
                    rmaVar.q2.start();
                    rmaVar.p2 = 0.0f;
                }
                rmaVar.M1[1].setTranslationY((-(vlaVar.getMeasuredHeight() - nm.M(48.0f))) + rmaVar.o2 + rmaVar.n2 + ((1.0f - getAlpha()) * (vlaVar.getMeasuredHeight() - nm.M(48.0f))));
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
                accessibilityNodeInfo.setText(ki6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
                    this.b.M1[1].setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
