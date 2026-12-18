package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class dj9 extends xf0 {
    public final boolean K;
    public final ej9 L;

    public dj9(ej9 ej9Var, Context context, int i) {
        super(context);
        this.L = ej9Var;
        this.K = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ej9 ej9Var = this.L;
        ya2 ya2Var = ej9Var.I;
        zh7 zh7Var = ej9.L;
        if (this.K) {
            ya2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            mob.h(ej9Var.H, canvas, getImageReceiver(), ya2Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
