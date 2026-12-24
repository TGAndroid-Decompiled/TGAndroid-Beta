package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class k54 extends mf0 {
    public final l54 H;

    public k54(l54 l54Var, Context context) {
        super(context);
        this.H = l54Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        l54 l54Var = this.H;
        n54 n54Var = l54Var.d;
        boolean z = l54Var.c;
        if (!z) {
            if (uz6.e0(n54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && n54Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), n54Var.t1);
            }
        }
    }
}
