package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class f84 extends xf0 {
    public final g84 K;

    public f84(g84 g84Var, Context context) {
        super(context);
        this.K = g84Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        g84 g84Var = this.K;
        i84 i84Var = g84Var.d;
        boolean z = g84Var.c;
        if (!z) {
            if (l47.d0(i84Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && i84Var.w1 != null) {
                canvas.drawCircle(canvas.getWidth() - cm.M(8.0f), cm.M(14.0f), cm.M(3.0f), i84Var.w1);
            }
        }
    }
}
