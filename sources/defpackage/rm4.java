package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class rm4 extends FrameLayout {
    public final byte a;
    public final zm4 b;

    public rm4(zm4 zm4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = zm4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                zm4 zm4Var = this.b;
                u2a u2aVar = zm4Var.J;
                if (u2aVar != null && u2aVar.a()) {
                    zm4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    zm4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                zm4 zm4Var = this.b;
                qic qicVar = zm4Var.I;
                if (qicVar.j) {
                    qicVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    qicVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                zm4Var.b.v0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
