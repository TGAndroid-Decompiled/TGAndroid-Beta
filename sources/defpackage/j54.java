package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class j54 extends mf0 {
    public final k54 H;

    public j54(k54 k54Var, Context context) {
        super(context);
        this.H = k54Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k54 k54Var = this.H;
        m54 m54Var = k54Var.d;
        boolean z = k54Var.c;
        if (!z) {
            if (my6.d0(m54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && m54Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), m54Var.t1);
            }
        }
    }
}
