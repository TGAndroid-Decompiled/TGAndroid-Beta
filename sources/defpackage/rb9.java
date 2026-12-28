package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class rb9 extends cg0 {
    public final boolean K;
    public final sb9 L;

    public rb9(sb9 sb9Var, Context context, int i) {
        super(context);
        this.L = sb9Var;
        this.K = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        sb9 sb9Var = this.L;
        q92 q92Var = sb9Var.I;
        ac7 ac7Var = sb9.L;
        if (this.K) {
            q92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            teb.h(sb9Var.H, canvas, getImageReceiver(), q92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
