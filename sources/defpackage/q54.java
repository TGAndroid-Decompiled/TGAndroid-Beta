package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class q54 extends cg0 {
    public final r54 K;

    public q54(r54 r54Var, Context context) {
        super(context);
        this.K = r54Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        r54 r54Var = this.K;
        t54 t54Var = r54Var.d;
        boolean z = r54Var.c;
        if (!z) {
            if (sy6.e0(t54Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((rrc) getTag()).set.id)) && t54Var.w1 != null) {
                canvas.drawCircle(canvas.getWidth() - nm.M(8.0f), nm.M(14.0f), nm.M(3.0f), t54Var.w1);
            }
        }
    }
}
