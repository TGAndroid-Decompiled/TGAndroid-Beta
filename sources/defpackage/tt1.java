package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class tt1 extends FrameLayout {
    public float a;
    public float b;
    public final hw1 c;

    public tt1(hw1 hw1Var, Activity activity) {
        super(activity);
        this.c = hw1Var;
        setOnLongClickListener(new xt(this, (byte) 2));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hw1 hw1Var = this.c;
        if (view == hw1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), am.M(48.0f));
        }
        kua[] kuaVarArr = hw1Var.S2;
        if (view != kuaVarArr[0] && view != kuaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == hw1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - am.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hw1 hw1Var = this.c;
        if (hw1Var.P2) {
            int i3 = 0;
            while (true) {
                AnimatorSet[] animatorSetArr = hw1Var.W2;
                if (i3 < animatorSetArr.length) {
                    AnimatorSet animatorSet = animatorSetArr[i3];
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    i3++;
                } else {
                    hw1Var.P2 = false;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        hw1 hw1Var = this.c;
        if (action == 1) {
            hw1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            hw1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
