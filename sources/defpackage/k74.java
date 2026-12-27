package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class k74 extends FrameLayout {
    public final j94 a;

    public k74(j94 j94Var, Context context) {
        super(context);
        this.a = j94Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j94 j94Var = this.a;
        p74 p74Var = j94Var.M;
        l64 l64Var = j94Var.c0;
        w74 w74Var = j94Var.T;
        if (view != w74Var && view != l64Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = p74Var.getY() + p74Var.getMeasuredHeight() + 1.0f;
        if (view == w74Var && l64Var != null) {
            y = Math.max(y, l64Var.getY() + l64Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (an.M(16.0f) * j94Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
