package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class lp4 extends FrameLayout {
    public final byte a;
    public final tp4 b;

    public lp4(tp4 tp4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = tp4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                tp4 tp4Var = this.b;
                y9a y9aVar = tp4Var.J;
                if (y9aVar != null && y9aVar.a()) {
                    tp4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    tp4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                tp4 tp4Var = this.b;
                jsc jscVar = tp4Var.I;
                if (jscVar.j) {
                    jscVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    jscVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                tp4Var.b.s0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
