package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class s66 extends u1 {
    public final byte b = 1;

    public s66(Context context) {
        super(context, (byte) 9);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.b) {
            case 0:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                invalidate();
                return;
        }
    }

    public s66(y66 y66Var, Context context) {
        super(context, (byte) 9);
    }
}
