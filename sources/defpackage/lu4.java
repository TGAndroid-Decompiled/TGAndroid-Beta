package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class lu4 extends FrameLayout {
    public final byte a;
    public final su4 b;

    public lu4(su4 su4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = su4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                su4 su4Var = this.b;
                lha lhaVar = su4Var.K;
                if (lhaVar != null && lhaVar.a()) {
                    su4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    su4Var.K.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                su4 su4Var = this.b;
                t0d t0dVar = su4Var.J;
                if (t0dVar.j) {
                    t0dVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    t0dVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                su4Var.b.z0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
