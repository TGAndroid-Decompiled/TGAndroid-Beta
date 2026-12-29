package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class qc6 extends t1 {
    public final byte b = 1;

    public qc6(Context context) {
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

    public qc6(wc6 wc6Var, Context context) {
        super(context, (byte) 12);
    }
}
