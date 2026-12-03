package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class g00 extends l0b {
    Path H0;
    public final float[] I0;
    public final short J0;
    public final l00 K0;

    public g00(l00 l00Var, Context context, rtb rtbVar, e00 e00Var, v10 v10Var, v10 v10Var2, v10 v10Var3, v10 v10Var4, v10 v10Var5, v10 v10Var6, int i) {
        super(context, rtbVar, e00Var, v10Var, null, v10Var2, v10Var3, v10Var4, v10Var5, v10Var6);
        this.K0 = l00Var;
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
        return ol.M(this.J0);
    }

    @Override
    public final float getRealHeight() {
        return ol.M(this.J0);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        i00 i00Var = this.K0.T1;
        if (i00Var != null) {
            i00Var.invalidate();
        }
    }

    @Override
    public final void k(int i) {
        this.K0.T1.setRibbonColor(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = ol.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
