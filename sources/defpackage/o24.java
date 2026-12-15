package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class o24 extends FrameLayout {
    public final m54 a;

    public o24(m54 m54Var, Context context) {
        super(context);
        this.a = m54Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m54 m54Var = this.a;
        r24 r24Var = m54Var.p0;
        if (view == m54Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, r24Var.getY() + r24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
