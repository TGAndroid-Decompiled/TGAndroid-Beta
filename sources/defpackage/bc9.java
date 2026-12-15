package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class bc9 extends mf0 {
    public final boolean H;
    public final cc9 I;

    public bc9(cc9 cc9Var, Context context, int i) {
        super(context);
        this.I = cc9Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cc9 cc9Var = this.I;
        v92 v92Var = cc9Var.F;
        dc7 dc7Var = cc9.I;
        if (this.H) {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            ogb.h(cc9Var.E, canvas, getImageReceiver(), v92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
