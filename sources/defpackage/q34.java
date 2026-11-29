package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class q34 extends df0 {
    public final r34 H;

    public q34(r34 r34Var, Context context) {
        super(context);
        this.H = r34Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        r34 r34Var = this.H;
        t34 t34Var = r34Var.d;
        boolean z = r34Var.c;
        if (!z) {
            if (iu6.d0(t34Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && t34Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - hm.L(8.0f), hm.L(14.0f), hm.L(3.0f), t34Var.t1);
            }
        }
    }
}
