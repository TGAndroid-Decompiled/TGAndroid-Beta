package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class jo4 extends FrameLayout {
    public final byte a;
    public final ro4 b;

    public jo4(ro4 ro4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ro4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                ro4 ro4Var = this.b;
                n4a n4aVar = ro4Var.J;
                if (n4aVar != null && n4aVar.a()) {
                    ro4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    ro4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                ro4 ro4Var = this.b;
                tkc tkcVar = ro4Var.I;
                if (tkcVar.j) {
                    tkcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    tkcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                ro4Var.b.w0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
