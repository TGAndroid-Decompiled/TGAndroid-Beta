package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class os1 extends FrameLayout {
    public float a;
    public float b;
    public final cv1 c;

    public os1(cv1 cv1Var, Activity activity) {
        super(activity);
        this.c = cv1Var;
        setOnLongClickListener(new ys(this, (byte) 2));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cv1 cv1Var = this.c;
        if (view == cv1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), hl.M(48.0f));
        }
        xpa[] xpaVarArr = cv1Var.S2;
        if (view != xpaVarArr[0] && view != xpaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == cv1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - hl.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        cv1 cv1Var = this.c;
        if (cv1Var.P2) {
            int i3 = 0;
            while (true) {
                AnimatorSet[] animatorSetArr = cv1Var.W2;
                if (i3 < animatorSetArr.length) {
                    AnimatorSet animatorSet = animatorSetArr[i3];
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    i3++;
                } else {
                    cv1Var.P2 = false;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        cv1 cv1Var = this.c;
        if (action == 1) {
            cv1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            cv1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
