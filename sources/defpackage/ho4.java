package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class ho4 extends FrameLayout {
    public final byte a;
    public final po4 b;

    public ho4(po4 po4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = po4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                po4 po4Var = this.b;
                m4a m4aVar = po4Var.J;
                if (m4aVar != null && m4aVar.a()) {
                    po4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    po4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                po4 po4Var = this.b;
                skc skcVar = po4Var.I;
                if (skcVar.j) {
                    skcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    skcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                po4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
