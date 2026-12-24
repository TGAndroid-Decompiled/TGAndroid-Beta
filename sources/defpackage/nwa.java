package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class nwa extends FrameLayout {
    public final byte a;
    public final jxa b;

    public nwa(jxa jxaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jxaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                jxa jxaVar = this.b;
                io0 io0Var = jxaVar.Q2;
                io0Var.setBounds(0, (int) jxaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                io0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, jxaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                jxa jxaVar = this.b;
                nwa nwaVar = jxaVar.l1;
                float f = jxaVar.p2;
                if (f != 0.0f && f != nwaVar.getTop() + jxaVar.p2) {
                    ValueAnimator valueAnimator = jxaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = jxaVar.p2 - (nwaVar.getTop() + jxaVar.o2);
                    jxaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    jxaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new mia(this, (byte) 8));
                    jxaVar.q2.setInterpolator(m93.f);
                    jxaVar.q2.setDuration(200L);
                    jxaVar.q2.start();
                    jxaVar.p2 = 0.0f;
                }
                jxaVar.M1[1].setTranslationY((-(nwaVar.getMeasuredHeight() - cn.M(48.0f))) + jxaVar.o2 + jxaVar.n2 + ((1.0f - getAlpha()) * (nwaVar.getMeasuredHeight() - cn.M(48.0f))));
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
                accessibilityNodeInfo.setText(xo6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
