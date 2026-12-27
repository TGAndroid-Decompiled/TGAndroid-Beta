package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class rd8 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public float a0;
    public float b0;
    public final p71 c0;
    public boolean d0;

    public rd8(sd8 sd8Var, Context context) {
        super(context, sd8Var.m1);
        this.c0 = new p71(this);
        this.d0 = true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float a = this.c0.a(0.05f);
        int i = (a > 1.0f ? 1 : (a == 1.0f ? 0 : -1));
        if (i < 0) {
            canvas.save();
            canvas.scale(a, a, this.a0, this.b0);
        }
        super.dispatchDraw(canvas);
        if (i < 0) {
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        p71 p71Var = this.c0;
        if (action == 0) {
            this.a0 = motionEvent.getX();
            this.b0 = motionEvent.getY();
            p71Var.c(this.d0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            p71Var.c(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
