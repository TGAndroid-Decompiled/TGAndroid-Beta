package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class c10 extends vxa {
    Path L0;
    public final float[] M0;
    public final short N0;
    public final g10 O0;

    public c10(g10 g10Var, Context context, wue wueVar, mz mzVar, u20 u20Var, u20 u20Var2, u20 u20Var3, u20 u20Var4, u20 u20Var5, u20 u20Var6, int i) {
        super(context, wueVar, mzVar, u20Var, null, u20Var2, u20Var3, u20Var4, u20Var5, u20Var6);
        this.O0 = g10Var;
        this.N0 = i;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.L0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final int getFinalHeight() {
        return pm.M(this.N0);
    }

    @Override
    public final float getRealHeight() {
        return pm.M(this.N0);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        d10 d10Var = this.O0.W1;
        if (d10Var != null) {
            d10Var.invalidate();
        }
    }

    @Override
    public final void k(int i) {
        this.O0.W1.setRibbonColor(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pm.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
