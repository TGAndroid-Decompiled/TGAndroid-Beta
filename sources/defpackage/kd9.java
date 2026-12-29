package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class kd9 extends cg0 {
    public final boolean K;
    public final ld9 L;

    public kd9(ld9 ld9Var, Context context, int i) {
        super(context);
        this.L = ld9Var;
        this.K = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ld9 ld9Var = this.L;
        r92 r92Var = ld9Var.I;
        gd7 gd7Var = ld9.L;
        if (this.K) {
            r92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            mgb.h(ld9Var.H, canvas, getImageReceiver(), r92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
