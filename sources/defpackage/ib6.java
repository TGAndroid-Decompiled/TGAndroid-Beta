package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ib6 extends u1 {
    public final byte b = 1;

    public ib6(Context context) {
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

    public ib6(ob6 ob6Var, Context context) {
        super(context, (byte) 9);
    }
}
