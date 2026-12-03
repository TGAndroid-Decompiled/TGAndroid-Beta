package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class o44 extends af0 {
    public final p44 H;

    public o44(p44 p44Var, Context context) {
        super(context);
        this.H = p44Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        p44 p44Var = this.H;
        r44 r44Var = p44Var.d;
        boolean z = p44Var.c;
        if (!z) {
            if (gw6.d0(r44Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && r44Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - ol.M(8.0f), ol.M(14.0f), ol.M(3.0f), r44Var.t1);
            }
        }
    }
}
