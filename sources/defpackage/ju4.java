package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class ju4 extends FrameLayout {
    public final byte a;
    public final qu4 b;

    public ju4(qu4 qu4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = qu4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                qu4 qu4Var = this.b;
                lga lgaVar = qu4Var.K;
                if (lgaVar != null && lgaVar.a()) {
                    qu4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    qu4Var.K.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                qu4 qu4Var = this.b;
                hzc hzcVar = qu4Var.J;
                if (hzcVar.j) {
                    hzcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    hzcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                qu4Var.b.z0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
