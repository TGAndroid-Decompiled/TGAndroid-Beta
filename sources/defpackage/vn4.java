package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class vn4 extends FrameLayout {
    public final byte a;
    public final do4 b;

    public vn4(do4 do4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = do4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                do4 do4Var = this.b;
                d3a d3aVar = do4Var.K;
                if (d3aVar != null && d3aVar.a()) {
                    do4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    do4Var.K.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                do4 do4Var = this.b;
                imf imfVar = do4Var.J;
                if (imfVar.j) {
                    imfVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    imfVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                do4Var.b.t0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
