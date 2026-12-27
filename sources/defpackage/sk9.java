package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class sk9 extends vg0 {
    public final boolean K;
    public final tk9 L;

    public sk9(tk9 tk9Var, Context context, int i) {
        super(context);
        this.L = tk9Var;
        this.K = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        tk9 tk9Var = this.L;
        rb2 rb2Var = tk9Var.I;
        bj7 bj7Var = tk9.L;
        if (this.K) {
            rb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            dqb.h(tk9Var.H, canvas, getImageReceiver(), rb2Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
