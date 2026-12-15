package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class m54 extends mf0 {
    public final n54 H;

    public m54(n54 n54Var, Context context) {
        super(context);
        this.H = n54Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        n54 n54Var = this.H;
        p54 p54Var = n54Var.d;
        boolean z = n54Var.c;
        if (!z) {
            if (sy6.d0(p54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && p54Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), p54Var.t1);
            }
        }
    }
}
