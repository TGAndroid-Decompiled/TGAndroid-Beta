package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class l59 extends de0 {
    public final boolean H;
    public final m59 I;

    public l59(m59 m59Var, Context context, int i) {
        super(context);
        this.I = m59Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        m59 m59Var = this.I;
        g82 g82Var = m59Var.F;
        d77 d77Var = m59.I;
        if (this.H) {
            g82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            i9b.h(m59Var.E, canvas, getImageReceiver(), g82Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
