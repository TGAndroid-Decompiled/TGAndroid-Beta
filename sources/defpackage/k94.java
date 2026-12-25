package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class k94 extends yg0 {
    public final l94 K;

    public k94(l94 l94Var, Context context) {
        super(context);
        this.K = l94Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        l94 l94Var = this.K;
        n94 n94Var = l94Var.d;
        boolean z = l94Var.c;
        if (!z) {
            if (i57.e0(n94Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && n94Var.w1 != null) {
                canvas.drawCircle(canvas.getWidth() - cn.M(8.0f), cn.M(14.0f), cn.M(3.0f), n94Var.w1);
            }
        }
    }
}
