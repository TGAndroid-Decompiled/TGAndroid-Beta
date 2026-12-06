package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class uka extends FrameLayout {
    public final byte a;
    public final qla b;

    public uka(qla qlaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qlaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                qla qlaVar = this.b;
                lm0 lm0Var = qlaVar.N2;
                lm0Var.setBounds(0, (int) qlaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                lm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, qlaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                qla qlaVar = this.b;
                uka ukaVar = qlaVar.i1;
                float f = qlaVar.m2;
                if (f != 0.0f && f != ukaVar.getTop() + qlaVar.m2) {
                    ValueAnimator valueAnimator = qlaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = qlaVar.m2 - (ukaVar.getTop() + qlaVar.l2);
                    qlaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    qlaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new dba(this, (byte) 3));
                    qlaVar.n2.setInterpolator(n63.f);
                    qlaVar.n2.setDuration(200L);
                    qlaVar.n2.start();
                    qlaVar.m2 = 0.0f;
                }
                qlaVar.J1[1].setTranslationY((-(ukaVar.getMeasuredHeight() - ul.M(48.0f))) + qlaVar.l2 + qlaVar.k2 + ((1.0f - getAlpha()) * (ukaVar.getMeasuredHeight() - ul.M(48.0f))));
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
                accessibilityNodeInfo.setText(fg6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
