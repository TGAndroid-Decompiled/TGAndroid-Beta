package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class u79 extends ne0 {
    public final boolean H;
    public final v79 I;

    public u79(v79 v79Var, Context context, int i) {
        super(context);
        this.I = v79Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        v79 v79Var = this.I;
        b92 b92Var = v79Var.F;
        f97 f97Var = v79.I;
        if (this.H) {
            b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            vbb.h(v79Var.E, canvas, getImageReceiver(), b92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
