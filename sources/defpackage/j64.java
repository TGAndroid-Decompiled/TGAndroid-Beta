package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class j64 extends FrameLayout {
    public final i84 a;

    public j64(i84 i84Var, Context context) {
        super(context);
        this.a = i84Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i84 i84Var = this.a;
        o64 o64Var = i84Var.M;
        k54 k54Var = i84Var.c0;
        v64 v64Var = i84Var.T;
        if (view != v64Var && view != k54Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = o64Var.getY() + o64Var.getMeasuredHeight() + 1.0f;
        if (view == v64Var && k54Var != null) {
            y = Math.max(y, k54Var.getY() + k54Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (cm.M(16.0f) * i84Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
