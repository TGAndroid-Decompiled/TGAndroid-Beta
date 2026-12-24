package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class m94 extends yg0 {
    public final n94 K;

    public m94(n94 n94Var, Context context) {
        super(context);
        this.K = n94Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        n94 n94Var = this.K;
        p94 p94Var = n94Var.d;
        boolean z = n94Var.c;
        if (!z) {
            if (x57.e0(p94Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && p94Var.w1 != null) {
                canvas.drawCircle(canvas.getWidth() - cn.M(8.0f), cn.M(14.0f), cn.M(3.0f), p94Var.w1);
            }
        }
    }
}
