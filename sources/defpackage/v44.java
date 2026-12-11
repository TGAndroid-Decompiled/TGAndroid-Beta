package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class v44 extends lf0 {
    public final w44 H;

    public v44(w44 w44Var, Context context) {
        super(context);
        this.H = w44Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        w44 w44Var = this.H;
        y44 y44Var = w44Var.d;
        boolean z = w44Var.c;
        if (!z) {
            if (rx6.d0(y44Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && y44Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - am.M(8.0f), am.M(14.0f), am.M(3.0f), y44Var.t1);
            }
        }
    }
}
