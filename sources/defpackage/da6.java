package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class da6 extends u1 {
    public final byte b = 1;

    public da6(Context context) {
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

    public da6(ja6 ja6Var, Context context) {
        super(context, (byte) 9);
    }
}
