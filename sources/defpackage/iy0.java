package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
public final class iy0 extends py0 {
    public final ry0 I;

    public iy0(ry0 ry0Var, Context context) {
        super(ry0Var, context);
        this.I = ry0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.I.T(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        try {
            return super.drawChild(canvas, view, j);
        } catch (Exception e) {
            zf4.g(e, true);
            return true;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new dz(this, (byte) 3));
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ry0 ry0Var = this.I;
        ry0Var.f = null;
        ry0Var.c.requestApplyInsets();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }
}
