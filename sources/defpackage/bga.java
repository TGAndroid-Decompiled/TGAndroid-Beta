package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class bga extends FrameLayout {
    public final byte a;
    public final xga b;

    public bga(xga xgaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xgaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                xga xgaVar = this.b;
                jl0 jl0Var = xgaVar.R2;
                jl0Var.setBounds(0, (int) xgaVar.p2, getMeasuredWidth(), getMeasuredHeight());
                jl0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, xgaVar.p2, getMeasuredWidth(), getMeasuredHeight());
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
                xga xgaVar = this.b;
                bga bgaVar = xgaVar.m1;
                float f = xgaVar.q2;
                if (f != 0.0f && f != bgaVar.getTop() + xgaVar.q2) {
                    ValueAnimator valueAnimator = xgaVar.r2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = xgaVar.q2 - (bgaVar.getTop() + xgaVar.p2);
                    xgaVar.p2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    xgaVar.r2 = ofFloat;
                    ofFloat.addUpdateListener(new k69(this, (byte) 25));
                    xgaVar.r2.setInterpolator(t43.f);
                    xgaVar.r2.setDuration(200L);
                    xgaVar.r2.start();
                    xgaVar.q2 = 0.0f;
                }
                xgaVar.N1[1].setTranslationY((-(bgaVar.getMeasuredHeight() - gl.M(48.0f))) + xgaVar.p2 + xgaVar.o2 + ((1.0f - getAlpha()) * (bgaVar.getMeasuredHeight() - gl.M(48.0f))));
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
                accessibilityNodeInfo.setText(sc6.G(this.b.P1.m(), "AccDescrShareInChats", new Object[0]));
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
                    this.b.N1[1].setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
