package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class k78 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public float U;
    public float V;
    public final b61 W;
    public boolean a0;

    public k78(l78 l78Var, Context context) {
        super(context, l78Var.j1);
        this.W = new b61(this);
        this.a0 = true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float a = this.W.a(0.05f);
        int i = (a > 1.0f ? 1 : (a == 1.0f ? 0 : -1));
        if (i < 0) {
            canvas.save();
            canvas.scale(a, a, this.U, this.V);
        }
        super.dispatchDraw(canvas);
        if (i < 0) {
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        b61 b61Var = this.W;
        if (action == 0) {
            this.U = motionEvent.getX();
            this.V = motionEvent.getY();
            b61Var.c(this.a0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            b61Var.c(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
