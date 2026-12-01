package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class iia extends FrameLayout {
    public final byte a;
    public final fja b;

    public iia(fja fjaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = fjaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                fja fjaVar = this.b;
                ul0 ul0Var = fjaVar.N2;
                ul0Var.setBounds(0, (int) fjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                ul0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, fjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                fja fjaVar = this.b;
                iia iiaVar = fjaVar.i1;
                float f = fjaVar.m2;
                if (f != 0.0f && f != iiaVar.getTop() + fjaVar.m2) {
                    ValueAnimator valueAnimator = fjaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = fjaVar.m2 - (iiaVar.getTop() + fjaVar.l2);
                    fjaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    fjaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new t79(this, (byte) 29));
                    fjaVar.n2.setInterpolator(q53.f);
                    fjaVar.n2.setDuration(200L);
                    fjaVar.n2.start();
                    fjaVar.m2 = 0.0f;
                }
                fjaVar.J1[1].setTranslationY((-(iiaVar.getMeasuredHeight() - gl.M(48.0f))) + fjaVar.l2 + fjaVar.k2 + ((1.0f - getAlpha()) * (iiaVar.getMeasuredHeight() - gl.M(48.0f))));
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
                accessibilityNodeInfo.setText(ue6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
