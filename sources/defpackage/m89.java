package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class m89 extends af0 {
    public final boolean H;
    public final n89 I;

    public m89(n89 n89Var, Context context, int i) {
        super(context);
        this.I = n89Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        n89 n89Var = this.I;
        o92 o92Var = n89Var.F;
        z97 z97Var = n89.I;
        if (this.H) {
            o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            ncb.h(n89Var.E, canvas, getImageReceiver(), o92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
