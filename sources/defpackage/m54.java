package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class m54 extends FrameLayout {
    public final i84 a;

    public m54(i84 i84Var, Context context) {
        super(context);
        this.a = i84Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i84 i84Var = this.a;
        p54 p54Var = i84Var.s0;
        if (view == i84Var.l0) {
            canvas.save();
            canvas.clipRect(0.0f, p54Var.getY() + p54Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
