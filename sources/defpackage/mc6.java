package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class mc6 extends t1 {
    public final byte b = 1;

    public mc6(Context context) {
        super(context, (byte) 12);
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

    public mc6(sc6 sc6Var, Context context) {
        super(context, (byte) 12);
    }
}
