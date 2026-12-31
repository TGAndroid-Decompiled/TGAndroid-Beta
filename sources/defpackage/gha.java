package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class gha extends FrameLayout {
    public final byte a;
    public final bia b;

    public gha(bia biaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = biaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                bia biaVar = this.b;
                cn0 cn0Var = biaVar.Q2;
                cn0Var.setBounds(0, (int) biaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                cn0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, biaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
                bia biaVar = this.b;
                gha ghaVar = biaVar.l1;
                float f = biaVar.p2;
                if (f != 0.0f && f != ghaVar.getTop() + biaVar.p2) {
                    ValueAnimator valueAnimator = biaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = biaVar.p2 - (ghaVar.getTop() + biaVar.o2);
                    biaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    biaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new f2a(this, (byte) 9));
                    biaVar.q2.setInterpolator(t43.f);
                    biaVar.q2.setDuration(200L);
                    biaVar.q2.start();
                    biaVar.p2 = 0.0f;
                }
                biaVar.M1[1].setTranslationY((-(ghaVar.getMeasuredHeight() - pm.M(48.0f))) + biaVar.o2 + biaVar.n2 + ((1.0f - getAlpha()) * (ghaVar.getMeasuredHeight() - pm.M(48.0f))));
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
                accessibilityNodeInfo.setText(rf6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
