package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class de9 extends mf0 {
    public final boolean H;
    public final ee9 I;

    public de9(ee9 ee9Var, Context context, int i) {
        super(context);
        this.I = ee9Var;
        this.H = i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ee9 ee9Var = this.I;
        u92 u92Var = ee9Var.F;
        ld7 ld7Var = ee9.I;
        if (this.H) {
            u92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            oib.h(ee9Var.E, canvas, getImageReceiver(), u92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
