package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class t34 extends ne0 {
    public final u34 H;

    public t34(u34 u34Var, Context context) {
        super(context);
        this.H = u34Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        u34 u34Var = this.H;
        w34 w34Var = u34Var.d;
        boolean z = u34Var.c;
        if (!z) {
            if (nv6.d0(w34Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && w34Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - gl.M(8.0f), gl.M(14.0f), gl.M(3.0f), w34Var.t1);
            }
        }
    }
}
