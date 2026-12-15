package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class kp4 extends FrameLayout {
    public final byte a;
    public final rp4 b;

    public kp4(rp4 rp4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = rp4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                rp4 rp4Var = this.b;
                x7a x7aVar = rp4Var.J;
                if (x7aVar != null && x7aVar.a()) {
                    rp4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    rp4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                rp4 rp4Var = this.b;
                toc tocVar = rp4Var.I;
                if (tocVar.j) {
                    tocVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    tocVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                rp4Var.b.p2(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
