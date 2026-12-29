package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class rna extends FrameLayout {
    public final byte a;
    public final noa b;

    public rna(noa noaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = noaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                noa noaVar = this.b;
                in0 in0Var = noaVar.Q2;
                in0Var.setBounds(0, (int) noaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                in0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, noaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                noa noaVar = this.b;
                rna rnaVar = noaVar.l1;
                float f = noaVar.p2;
                if (f != 0.0f && f != rnaVar.getTop() + noaVar.p2) {
                    ValueAnimator valueAnimator = noaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = noaVar.p2 - (rnaVar.getTop() + noaVar.o2);
                    noaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    noaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new f8a(this, (byte) 9));
                    noaVar.q2.setInterpolator(i63.f);
                    noaVar.q2.setDuration(200L);
                    noaVar.q2.start();
                    noaVar.p2 = 0.0f;
                }
                noaVar.M1[1].setTranslationY((-(rnaVar.getMeasuredHeight() - nm.M(48.0f))) + noaVar.o2 + noaVar.n2 + ((1.0f - getAlpha()) * (rnaVar.getMeasuredHeight() - nm.M(48.0f))));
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
                accessibilityNodeInfo.setText(fj6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
