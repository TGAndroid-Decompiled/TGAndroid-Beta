package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class ft4 extends FrameLayout {
    public final byte a;
    public final nt4 b;

    public ft4(nt4 nt4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = nt4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                nt4 nt4Var = this.b;
                vfa vfaVar = nt4Var.K;
                if (vfaVar != null && vfaVar.a()) {
                    nt4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    nt4Var.K.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                nt4 nt4Var = this.b;
                iyc iycVar = nt4Var.J;
                if (iycVar.j) {
                    iycVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    iycVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                nt4Var.b.t0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
