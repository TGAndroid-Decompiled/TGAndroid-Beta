package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class u24 extends de0 {
    public final v24 H;

    public u24(v24 v24Var, Context context) {
        super(context);
        this.H = v24Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        v24 v24Var = this.H;
        x24 x24Var = v24Var.d;
        boolean z = v24Var.c;
        if (!z) {
            if (ot6.d0(x24Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && x24Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - gl.M(8.0f), gl.M(14.0f), gl.M(3.0f), x24Var.t1);
            }
        }
    }
}
