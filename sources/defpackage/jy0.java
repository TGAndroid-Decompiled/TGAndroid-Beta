package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
public final class jy0 extends qy0 {
    public final sy0 L;

    public jy0(sy0 sy0Var, Context context) {
        super(sy0Var, context);
        this.L = sy0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.L.T(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        try {
            return super.drawChild(canvas, view, j);
        } catch (Exception e) {
            qe4.g(e, true);
            return true;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new pz(this, (byte) 3));
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        sy0 sy0Var = this.L;
        sy0Var.f = null;
        sy0Var.c.requestApplyInsets();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }
}
