package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class tm4 extends FrameLayout {
    public final byte a;
    public final an4 b;

    public tm4(an4 an4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = an4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                an4 an4Var = this.b;
                v1a v1aVar = an4Var.J;
                if (v1aVar != null && v1aVar.a()) {
                    an4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    an4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                an4 an4Var = this.b;
                thc thcVar = an4Var.I;
                if (thcVar.j) {
                    thcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    thcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                an4Var.b.v0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
