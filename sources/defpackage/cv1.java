package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class cv1 extends FrameLayout {
    public float a;
    public float b;
    public final rx1 c;

    public cv1(rx1 rx1Var, Activity activity) {
        super(activity);
        this.c = rx1Var;
        setOnLongClickListener(new yu(this, (byte) 2));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rx1 rx1Var = this.c;
        if (view == rx1Var.S2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), an.M(48.0f));
        }
        i5b[] i5bVarArr = rx1Var.W2;
        if (view != i5bVarArr[0] && view != i5bVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == rx1Var.S2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - an.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        rx1 rx1Var = this.c;
        if (rx1Var.T2) {
            int i3 = 0;
            while (true) {
                AnimatorSet[] animatorSetArr = rx1Var.a3;
                if (i3 < animatorSetArr.length) {
                    AnimatorSet animatorSet = animatorSetArr[i3];
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    i3++;
                } else {
                    rx1Var.T2 = false;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        rx1 rx1Var = this.c;
        if (action == 1) {
            rx1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            rx1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
