package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class io4 extends FrameLayout {
    public final byte a;
    public final qo4 b;

    public io4(qo4 qo4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = qo4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                qo4 qo4Var = this.b;
                n4a n4aVar = qo4Var.J;
                if (n4aVar != null && n4aVar.a()) {
                    qo4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    qo4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                qo4 qo4Var = this.b;
                tkc tkcVar = qo4Var.I;
                if (tkcVar.j) {
                    tkcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    tkcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                qo4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
