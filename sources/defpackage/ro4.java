package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class ro4 extends FrameLayout {
    public final byte a;
    public final zo4 b;

    public ro4(zo4 zo4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = zo4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                zo4 zo4Var = this.b;
                v5a v5aVar = zo4Var.J;
                if (v5aVar != null && v5aVar.a()) {
                    zo4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    zo4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                zo4 zo4Var = this.b;
                hmc hmcVar = zo4Var.I;
                if (hmcVar.j) {
                    hmcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    hmcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                zo4Var.b.u0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
