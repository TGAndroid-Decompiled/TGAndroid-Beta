package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class bja extends FrameLayout {
    public final byte a;
    public final yja b;

    public bja(yja yjaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = yjaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                yja yjaVar = this.b;
                gm0 gm0Var = yjaVar.N2;
                gm0Var.setBounds(0, (int) yjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                gm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, yjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                yja yjaVar = this.b;
                bja bjaVar = yjaVar.i1;
                float f = yjaVar.m2;
                if (f != 0.0f && f != bjaVar.getTop() + yjaVar.m2) {
                    ValueAnimator valueAnimator = yjaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = yjaVar.m2 - (bjaVar.getTop() + yjaVar.l2);
                    yjaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    yjaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new o89(this, (byte) 29));
                    yjaVar.n2.setInterpolator(j63.f);
                    yjaVar.n2.setDuration(200L);
                    yjaVar.n2.start();
                    yjaVar.m2 = 0.0f;
                }
                yjaVar.J1[1].setTranslationY((-(bjaVar.getMeasuredHeight() - ol.M(48.0f))) + yjaVar.l2 + yjaVar.k2 + ((1.0f - getAlpha()) * (bjaVar.getMeasuredHeight() - ol.M(48.0f))));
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
                accessibilityNodeInfo.setText(of6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
