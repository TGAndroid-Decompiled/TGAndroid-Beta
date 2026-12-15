package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class ec9 extends mf0 {
    public final boolean H;
    public final fc9 I;

    public ec9(fc9 fc9Var, Context context, int i) {
        super(context);
        this.I = fc9Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fc9 fc9Var = this.I;
        v92 v92Var = fc9Var.F;
        hc7 hc7Var = fc9.I;
        if (this.H) {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            rgb.h(fc9Var.E, canvas, getImageReceiver(), v92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
