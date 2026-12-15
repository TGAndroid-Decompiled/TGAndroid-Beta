package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class np4 extends FrameLayout {
    public final byte a;
    public final up4 b;

    public np4(up4 up4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = up4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                up4 up4Var = this.b;
                b8a b8aVar = up4Var.J;
                if (b8aVar != null && b8aVar.a()) {
                    up4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    up4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                up4 up4Var = this.b;
                cpc cpcVar = up4Var.I;
                if (cpcVar.j) {
                    cpcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    cpcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                up4Var.b.p2(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
