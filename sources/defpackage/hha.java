package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class hha extends FrameLayout {
    public final byte a;
    public final dia b;

    public hha(dia diaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = diaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                dia diaVar = this.b;
                jl0 jl0Var = diaVar.R2;
                jl0Var.setBounds(0, (int) diaVar.p2, getMeasuredWidth(), getMeasuredHeight());
                jl0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, diaVar.p2, getMeasuredWidth(), getMeasuredHeight());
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
                dia diaVar = this.b;
                hha hhaVar = diaVar.m1;
                float f = diaVar.q2;
                if (f != 0.0f && f != hhaVar.getTop() + diaVar.q2) {
                    ValueAnimator valueAnimator = diaVar.r2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = diaVar.q2 - (hhaVar.getTop() + diaVar.p2);
                    diaVar.p2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    diaVar.r2 = ofFloat;
                    ofFloat.addUpdateListener(new q79(this, (byte) 25));
                    diaVar.r2.setInterpolator(v43.f);
                    diaVar.r2.setDuration(200L);
                    diaVar.r2.start();
                    diaVar.q2 = 0.0f;
                }
                diaVar.N1[1].setTranslationY((-(hhaVar.getMeasuredHeight() - hl.M(48.0f))) + diaVar.p2 + diaVar.o2 + ((1.0f - getAlpha()) * (hhaVar.getMeasuredHeight() - hl.M(48.0f))));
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
                accessibilityNodeInfo.setText(xd6.G(this.b.P1.m(), "AccDescrShareInChats", new Object[0]));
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
