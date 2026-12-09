package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class jb9 extends lf0 {
    public final boolean H;
    public final kb9 I;

    public jb9(kb9 kb9Var, Context context, int i) {
        super(context);
        this.I = kb9Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kb9 kb9Var = this.I;
        x92 x92Var = kb9Var.F;
        vb7 vb7Var = kb9.I;
        if (this.H) {
            x92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            hfb.h(kb9Var.E, canvas, getImageReceiver(), x92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
