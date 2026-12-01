package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class at1 extends FrameLayout {
    public float a;
    public float b;
    public final ov1 c;

    public at1(ov1 ov1Var, Activity activity) {
        super(activity);
        this.c = ov1Var;
        setOnLongClickListener(new xs(this, (byte) 2));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ov1 ov1Var = this.c;
        if (view == ov1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), gl.M(48.0f));
        }
        era[] eraVarArr = ov1Var.S2;
        if (view != eraVarArr[0] && view != eraVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == ov1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - gl.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ov1 ov1Var = this.c;
        if (ov1Var.P2) {
            int i3 = 0;
            while (true) {
                AnimatorSet[] animatorSetArr = ov1Var.W2;
                if (i3 < animatorSetArr.length) {
                    AnimatorSet animatorSet = animatorSetArr[i3];
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    i3++;
                } else {
                    ov1Var.P2 = false;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        ov1 ov1Var = this.c;
        if (action == 1) {
            ov1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            ov1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
