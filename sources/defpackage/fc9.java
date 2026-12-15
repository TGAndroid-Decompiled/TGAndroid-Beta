package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class fc9 extends mf0 {
    public final boolean H;
    public final gc9 I;

    public fc9(gc9 gc9Var, Context context, int i) {
        super(context);
        this.I = gc9Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        gc9 gc9Var = this.I;
        v92 v92Var = gc9Var.F;
        ic7 ic7Var = gc9.I;
        if (this.H) {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            sgb.h(gc9Var.E, canvas, getImageReceiver(), v92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
