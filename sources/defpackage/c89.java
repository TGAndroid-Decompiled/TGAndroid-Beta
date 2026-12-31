package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class c89 extends wf0 {
    public final boolean K;
    public final d89 L;

    public c89(d89 d89Var, Context context, int i) {
        super(context);
        this.L = d89Var;
        this.K = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d89 d89Var = this.L;
        k82 k82Var = d89Var.I;
        c97 c97Var = d89.L;
        if (this.K) {
            k82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            h9b.h(d89Var.H, canvas, getImageReceiver(), k82Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
