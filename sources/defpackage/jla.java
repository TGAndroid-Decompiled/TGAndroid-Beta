package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class jla extends FrameLayout {
    public final byte a;
    public final gma b;

    public jla(gma gmaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = gmaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                gma gmaVar = this.b;
                rm0 rm0Var = gmaVar.N2;
                rm0Var.setBounds(0, (int) gmaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                rm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, gmaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                gma gmaVar = this.b;
                jla jlaVar = gmaVar.i1;
                float f = gmaVar.m2;
                if (f != 0.0f && f != jlaVar.getTop() + gmaVar.m2) {
                    ValueAnimator valueAnimator = gmaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = gmaVar.m2 - (jlaVar.getTop() + gmaVar.l2);
                    gmaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    gmaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new oaa(this, (byte) 5));
                    gmaVar.n2.setInterpolator(r63.f);
                    gmaVar.n2.setDuration(200L);
                    gmaVar.n2.start();
                    gmaVar.m2 = 0.0f;
                }
                gmaVar.J1[1].setTranslationY((-(jlaVar.getMeasuredHeight() - am.M(48.0f))) + gmaVar.l2 + gmaVar.k2 + ((1.0f - getAlpha()) * (jlaVar.getMeasuredHeight() - am.M(48.0f))));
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
                accessibilityNodeInfo.setText(jh6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
