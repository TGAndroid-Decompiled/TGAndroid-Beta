package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.widget.FrameLayout;
public final class mm4 extends FrameLayout {
    public final byte a;
    public final um4 b;

    public mm4(um4 um4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = um4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.dispatchDraw(canvas);
                um4 um4Var = this.b;
                n1a n1aVar = um4Var.J;
                if (n1aVar != null && n1aVar.a()) {
                    um4Var.J.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    um4Var.J.draw(canvas);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm4.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                um4 um4Var = this.b;
                ihc ihcVar = um4Var.I;
                if (ihcVar.j) {
                    ihcVar.setBounds(getLeft(), getTop(), getRight(), getBottom());
                    ihcVar.draw(canvas);
                }
                canvas.save();
                canvas.translate(getLeft(), getTop());
                um4Var.b.v0(canvas, getRight() - getLeft(), getBottom() - getTop());
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
