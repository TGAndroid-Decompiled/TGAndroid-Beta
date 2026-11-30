package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class r69 extends de0 {
    public final boolean H;
    public final s69 I;

    public r69(s69 s69Var, Context context, int i) {
        super(context);
        this.I = s69Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        s69 s69Var = this.I;
        h82 h82Var = s69Var.F;
        f87 f87Var = s69.I;
        if (this.H) {
            h82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            pab.h(s69Var.E, canvas, getImageReceiver(), h82Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
