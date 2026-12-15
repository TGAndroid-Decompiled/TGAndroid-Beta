package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class jc6 extends u1 {
    public final byte b = 1;

    public jc6(Context context) {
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

    public jc6(pc6 pc6Var, Context context) {
        super(context, (byte) 9);
    }
}
