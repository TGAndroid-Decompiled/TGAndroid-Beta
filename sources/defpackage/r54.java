package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class r54 extends cg0 {
    public final s54 K;

    public r54(s54 s54Var, Context context) {
        super(context);
        this.K = s54Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s54 s54Var = this.K;
        u54 u54Var = s54Var.d;
        boolean z = s54Var.c;
        if (!z) {
            if (zz6.e0(u54Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((juc) getTag()).set.id)) && u54Var.w1 != null) {
                canvas.drawCircle(canvas.getWidth() - nm.M(8.0f), nm.M(14.0f), nm.M(3.0f), u54Var.w1);
            }
        }
    }
}
