package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class so4 extends FrameLayout {
    public final byte a;
    public final ap4 b;

    public so4(ap4 ap4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ap4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                ap4 ap4Var = this.b;
                f6a f6aVar = ap4Var.J;
                if (f6aVar != null && f6aVar.a()) {
                    ap4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    ap4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                ap4 ap4Var = this.b;
                omc omcVar = ap4Var.I;
                if (omcVar.j) {
                    omcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    omcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                ap4Var.b.E0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
