package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class eu4 extends FrameLayout {
    public final byte a;
    public final mu4 b;

    public eu4(mu4 mu4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = mu4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                mu4 mu4Var = this.b;
                dha dhaVar = mu4Var.K;
                if (dhaVar != null && dhaVar.a()) {
                    mu4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    mu4Var.K.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                mu4 mu4Var = this.b;
                yje yjeVar = mu4Var.J;
                if (yjeVar.j) {
                    yjeVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    yjeVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                mu4Var.b.x0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
