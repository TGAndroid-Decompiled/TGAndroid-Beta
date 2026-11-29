package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class mt1 extends FrameLayout {
    public float a;
    public float b;
    public final zv1 c;

    public mt1(zv1 zv1Var, Activity activity) {
        super(activity);
        this.c = zv1Var;
        setOnLongClickListener(new zt(this, (byte) 2));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zv1 zv1Var = this.c;
        if (view == zv1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), hm.L(48.0f));
        }
        yoa[] yoaVarArr = zv1Var.S2;
        if (view != yoaVarArr[0] && view != yoaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == zv1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - hm.L(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zv1 zv1Var = this.c;
        if (zv1Var.P2) {
            int i3 = 0;
            while (true) {
                AnimatorSet[] animatorSetArr = zv1Var.W2;
                if (i3 < animatorSetArr.length) {
                    AnimatorSet animatorSet = animatorSetArr[i3];
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    i3++;
                } else {
                    zv1Var.P2 = false;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        zv1 zv1Var = this.c;
        if (action == 1) {
            zv1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            zv1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
