package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class t44 extends gf0 {
    public final u44 H;

    public t44(u44 u44Var, Context context) {
        super(context);
        this.H = u44Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        u44 u44Var = this.H;
        w44 w44Var = u44Var.d;
        boolean z = u44Var.c;
        if (!z) {
            if (yw6.d0(w44Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && w44Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - ul.M(8.0f), ul.M(14.0f), ul.M(3.0f), w44Var.t1);
            }
        }
    }
}
