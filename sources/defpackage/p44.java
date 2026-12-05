package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class p44 extends bf0 {
    public final q44 H;

    public p44(q44 q44Var, Context context) {
        super(context);
        this.H = q44Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        q44 q44Var = this.H;
        s44 s44Var = q44Var.d;
        boolean z = q44Var.c;
        if (!z) {
            if (sw6.d0(s44Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && s44Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - pl.M(8.0f), pl.M(14.0f), pl.M(3.0f), s44Var.t1);
            }
        }
    }
}
