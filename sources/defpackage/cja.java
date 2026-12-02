package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class cja extends FrameLayout {
    public final byte a;
    public final zja b;

    public cja(zja zjaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                zja zjaVar = this.b;
                gm0 gm0Var = zjaVar.N2;
                gm0Var.setBounds(0, (int) zjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                gm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, zjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                zja zjaVar = this.b;
                cja cjaVar = zjaVar.i1;
                float f = zjaVar.m2;
                if (f != 0.0f && f != cjaVar.getTop() + zjaVar.m2) {
                    ValueAnimator valueAnimator = zjaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = zjaVar.m2 - (cjaVar.getTop() + zjaVar.l2);
                    zjaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    zjaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new p89(this, (byte) 29));
                    zjaVar.n2.setInterpolator(j63.f);
                    zjaVar.n2.setDuration(200L);
                    zjaVar.n2.start();
                    zjaVar.m2 = 0.0f;
                }
                zjaVar.J1[1].setTranslationY((-(cjaVar.getMeasuredHeight() - ol.M(48.0f))) + zjaVar.l2 + zjaVar.k2 + ((1.0f - getAlpha()) * (cjaVar.getMeasuredHeight() - ol.M(48.0f))));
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
                accessibilityNodeInfo.setText(pf6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
