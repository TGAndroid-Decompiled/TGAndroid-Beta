package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class mp4 extends FrameLayout {
    public final byte a;
    public final tp4 b;

    public mp4(tp4 tp4Var, Activity activity, byte b) {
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
                a8a a8aVar = tp4Var.J;
                if (a8aVar != null && a8aVar.a()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                tp4 tp4Var = this.b;
                apc apcVar = tp4Var.I;
                if (apcVar.j) {
                    apcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    apcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                tp4Var.b.p2(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
