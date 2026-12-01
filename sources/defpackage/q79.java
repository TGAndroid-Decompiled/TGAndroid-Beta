package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class q79 extends ne0 {
    public final boolean H;
    public final r79 I;

    public q79(r79 r79Var, Context context, int i) {
        super(context);
        this.I = r79Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        r79 r79Var = this.I;
        b92 b92Var = r79Var.F;
        f97 f97Var = r79.I;
        if (this.H) {
            b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            rbb.h(r79Var.E, canvas, getImageReceiver(), b92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
