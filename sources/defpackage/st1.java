package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class st1 extends FrameLayout {
    public float a;
    public float b;
    public final gw1 c;

    public st1(gw1 gw1Var, Activity activity) {
        super(activity);
        this.c = gw1Var;
        setOnLongClickListener(new rt(this, (byte) 2));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gw1 gw1Var = this.c;
        if (view == gw1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), ul.M(48.0f));
        }
        tta[] ttaVarArr = gw1Var.S2;
        if (view != ttaVarArr[0] && view != ttaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == gw1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - ul.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gw1 gw1Var = this.c;
        if (gw1Var.P2) {
            int i3 = 0;
            while (true) {
                AnimatorSet[] animatorSetArr = gw1Var.W2;
                if (i3 < animatorSetArr.length) {
                    AnimatorSet animatorSet = animatorSetArr[i3];
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    i3++;
                } else {
                    gw1Var.P2 = false;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        gw1 gw1Var = this.c;
        if (action == 1) {
            gw1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            gw1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
