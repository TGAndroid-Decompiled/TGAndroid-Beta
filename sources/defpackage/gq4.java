package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class gq4 extends FrameLayout {
    public final byte a;
    public final oq4 b;

    public gq4(oq4 oq4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = oq4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                oq4 oq4Var = this.b;
                j7a j7aVar = oq4Var.K;
                if (j7aVar != null && j7aVar.a()) {
                    oq4Var.K.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    oq4Var.K.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                oq4 oq4Var = this.b;
                jaf jafVar = oq4Var.J;
                if (jafVar.j) {
                    jafVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    jafVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                oq4Var.b.h0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
