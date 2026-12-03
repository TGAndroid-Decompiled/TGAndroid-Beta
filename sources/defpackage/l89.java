package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class l89 extends af0 {
    public final boolean H;
    public final m89 I;

    public l89(m89 m89Var, Context context, int i) {
        super(context);
        this.I = m89Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        m89 m89Var = this.I;
        o92 o92Var = m89Var.F;
        y97 y97Var = m89.I;
        if (this.H) {
            o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            mcb.h(m89Var.E, canvas, getImageReceiver(), o92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
