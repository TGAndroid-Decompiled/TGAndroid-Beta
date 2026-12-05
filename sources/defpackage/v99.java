package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class v99 extends bf0 {
    public final boolean H;
    public final w99 I;

    public v99(w99 w99Var, Context context, int i) {
        super(context);
        this.I = w99Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        w99 w99Var = this.I;
        o92 o92Var = w99Var.F;
        ka7 ka7Var = w99.I;
        if (this.H) {
            o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            deb.h(w99Var.E, canvas, getImageReceiver(), o92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
