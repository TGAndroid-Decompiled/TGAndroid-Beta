package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class nn4 extends FrameLayout {
    public final byte a;
    public final wn4 b;

    public nn4(wn4 wn4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = wn4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                wn4 wn4Var = this.b;
                x3a x3aVar = wn4Var.J;
                if (x3aVar != null && x3aVar.a()) {
                    wn4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    wn4Var.J.draw(canvas);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nn4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                wn4 wn4Var = this.b;
                yjc yjcVar = wn4Var.I;
                if (yjcVar.j) {
                    yjcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    yjcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                wn4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
