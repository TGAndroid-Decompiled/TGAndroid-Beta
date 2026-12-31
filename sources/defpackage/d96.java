package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class d96 extends t1 {
    public final byte b = 1;

    public d96(Context context) {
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

    public d96(i96 i96Var, Context context) {
        super(context, (byte) 12);
    }
}
