package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class nt1 extends FrameLayout {
    public float a;
    public float b;
    public final bw1 c;

    public nt1(bw1 bw1Var, Activity activity) {
        super(activity);
        this.c = bw1Var;
        setOnLongClickListener(new lt(this, (byte) 2));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bw1 bw1Var = this.c;
        if (view == bw1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), ol.M(48.0f));
        }
        ura[] uraVarArr = bw1Var.S2;
        if (view != uraVarArr[0] && view != uraVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == bw1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - ol.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        bw1 bw1Var = this.c;
        if (bw1Var.P2) {
            int i3 = 0;
            while (true) {
                AnimatorSet[] animatorSetArr = bw1Var.W2;
                if (i3 < animatorSetArr.length) {
                    AnimatorSet animatorSet = animatorSetArr[i3];
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    i3++;
                } else {
                    bw1Var.P2 = false;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        bw1 bw1Var = this.c;
        if (action == 1) {
            bw1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            bw1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
