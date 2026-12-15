package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class l54 extends mf0 {
    public final m54 H;

    public l54(m54 m54Var, Context context) {
        super(context);
        this.H = m54Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m54 m54Var = this.H;
        o54 o54Var = m54Var.d;
        boolean z = m54Var.c;
        if (!z) {
            if (py6.d0(o54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && o54Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), o54Var.t1);
            }
        }
    }
}
