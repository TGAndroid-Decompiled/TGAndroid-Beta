package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class t79 extends ne0 {
    public final boolean H;
    public final u79 I;

    public t79(u79 u79Var, Context context, int i) {
        super(context);
        this.I = u79Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        u79 u79Var = this.I;
        b92 b92Var = u79Var.F;
        g97 g97Var = u79.I;
        if (this.H) {
            b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            tbb.h(u79Var.E, canvas, getImageReceiver(), b92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
