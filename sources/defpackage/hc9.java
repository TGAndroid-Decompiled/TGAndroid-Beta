package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class hc9 extends mf0 {
    public final boolean H;
    public final ic9 I;

    public hc9(ic9 ic9Var, Context context, int i) {
        super(context);
        this.I = ic9Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ic9 ic9Var = this.I;
        v92 v92Var = ic9Var.F;
        kc7 kc7Var = ic9.I;
        if (this.H) {
            v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            ugb.h(ic9Var.E, canvas, getImageReceiver(), v92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
