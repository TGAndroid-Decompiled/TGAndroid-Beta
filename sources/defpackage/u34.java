package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class u34 extends ne0 {
    public final v34 H;

    public u34(v34 v34Var, Context context) {
        super(context);
        this.H = v34Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        v34 v34Var = this.H;
        x34 x34Var = v34Var.d;
        boolean z = v34Var.c;
        if (!z) {
            if (ov6.d0(x34Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && x34Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - gl.M(8.0f), gl.M(14.0f), gl.M(3.0f), x34Var.t1);
            }
        }
    }
}
