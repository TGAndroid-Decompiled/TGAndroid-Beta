package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
public final class px0 extends wx0 {
    public final yx0 I;

    public px0(yx0 yx0Var, Context context) {
        super(yx0Var, context);
        this.I = yx0Var;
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
            zd4.g(e, true);
            return true;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new az((byte) 3));
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        yx0 yx0Var = this.I;
        yx0Var.f = null;
        yx0Var.c.requestApplyInsets();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }
}
