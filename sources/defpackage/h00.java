package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class h00 extends z1b {
    Path H0;
    public final float[] I0;
    public final short J0;
    public final m00 K0;

    public h00(m00 m00Var, Context context, hvb hvbVar, f00 f00Var, w10 w10Var, w10 w10Var2, w10 w10Var3, w10 w10Var4, w10 w10Var5, w10 w10Var6, int i) {
        super(context, hvbVar, f00Var, w10Var, null, w10Var2, w10Var3, w10Var4, w10Var5, w10Var6);
        this.K0 = m00Var;
        this.J0 = i;
        this.H0 = new Path();
        this.I0 = new float[8];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.H0);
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
        return pl.M(this.J0);
    }

    @Override
    public final float getRealHeight() {
        return pl.M(this.J0);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        j00 j00Var = this.K0.T1;
        if (j00Var != null) {
            j00Var.invalidate();
        }
    }

    @Override
    public final void k(int i) {
        this.K0.T1.setRibbonColor(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pl.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
