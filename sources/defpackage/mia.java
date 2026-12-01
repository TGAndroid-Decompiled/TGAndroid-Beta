package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class mia extends FrameLayout {
    public final byte a;
    public final jja b;

    public mia(jja jjaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jjaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                jja jjaVar = this.b;
                ul0 ul0Var = jjaVar.N2;
                ul0Var.setBounds(0, (int) jjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                ul0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, jjaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                jja jjaVar = this.b;
                mia miaVar = jjaVar.i1;
                float f = jjaVar.m2;
                if (f != 0.0f && f != miaVar.getTop() + jjaVar.m2) {
                    ValueAnimator valueAnimator = jjaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = jjaVar.m2 - (miaVar.getTop() + jjaVar.l2);
                    jjaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    jjaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new x79(this, (byte) 29));
                    jjaVar.n2.setInterpolator(q53.f);
                    jjaVar.n2.setDuration(200L);
                    jjaVar.n2.start();
                    jjaVar.m2 = 0.0f;
                }
                jjaVar.J1[1].setTranslationY((-(miaVar.getMeasuredHeight() - gl.M(48.0f))) + jjaVar.l2 + jjaVar.k2 + ((1.0f - getAlpha()) * (miaVar.getMeasuredHeight() - gl.M(48.0f))));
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
