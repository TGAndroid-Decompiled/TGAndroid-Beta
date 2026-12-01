package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class on4 extends FrameLayout {
    public final byte a;
    public final xn4 b;

    public on4(xn4 xn4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = xn4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                xn4 xn4Var = this.b;
                w3a w3aVar = xn4Var.J;
                if (w3aVar != null && w3aVar.a()) {
                    xn4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    xn4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.on4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                xn4 xn4Var = this.b;
                vjc vjcVar = xn4Var.I;
                if (vjcVar.j) {
                    vjcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    vjcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                xn4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
