package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class ab9 extends lf0 {
    public final boolean H;
    public final bb9 I;

    public ab9(bb9 bb9Var, Context context, int i) {
        super(context);
        this.I = bb9Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        bb9 bb9Var = this.I;
        v92 v92Var = bb9Var.F;
        jb7 jb7Var = bb9.I;
        if (this.H) {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            cfb.h(bb9Var.E, canvas, getImageReceiver(), v92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
