package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class g94 extends vg0 {
    public final h94 K;

    public g94(h94 h94Var, Context context) {
        super(context);
        this.K = h94Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        h94 h94Var = this.K;
        j94 j94Var = h94Var.d;
        boolean z = h94Var.c;
        if (!z) {
            if (q57.e0(j94Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && j94Var.w1 != null) {
                canvas.drawCircle(canvas.getWidth() - an.M(8.0f), an.M(14.0f), an.M(3.0f), j94Var.w1);
            }
        }
    }
}
