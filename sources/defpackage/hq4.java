package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class hq4 extends FrameLayout {
    public final byte a;
    public final pq4 b;

    public hq4(pq4 pq4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = pq4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                pq4 pq4Var = this.b;
                e9a e9aVar = pq4Var.K;
                if (e9aVar != null && e9aVar.a()) {
                    pq4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    pq4Var.K.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                pq4 pq4Var = this.b;
                fef fefVar = pq4Var.J;
                if (fefVar.j) {
                    fefVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    fefVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                pq4Var.b.i0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
