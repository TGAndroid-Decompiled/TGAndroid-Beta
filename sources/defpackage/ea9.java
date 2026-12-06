package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class ea9 extends gf0 {
    public final boolean H;
    public final fa9 I;

    public ea9(fa9 fa9Var, Context context, int i) {
        super(context);
        this.I = fa9Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fa9 fa9Var = this.I;
        t92 t92Var = fa9Var.F;
        qa7 qa7Var = fa9.I;
        if (this.H) {
            t92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            meb.h(fa9Var.E, canvas, getImageReceiver(), t92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
