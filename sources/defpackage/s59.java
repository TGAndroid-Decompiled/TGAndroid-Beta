package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class s59 extends df0 {
    public final boolean H;
    public final t59 I;

    public s59(t59 t59Var, Context context, int i) {
        super(context);
        this.I = t59Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        t59 t59Var = this.I;
        d92 d92Var = t59Var.F;
        x77 x77Var = t59.I;
        if (this.H) {
            d92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            q9b.h(t59Var.E, canvas, getImageReceiver(), d92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
