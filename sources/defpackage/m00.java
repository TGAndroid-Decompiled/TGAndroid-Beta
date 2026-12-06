package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class m00 extends i2b {
    Path H0;
    public final float[] I0;
    public final short J0;
    public final r00 K0;

    public m00(r00 r00Var, Context context, nvb nvbVar, k00 k00Var, b20 b20Var, b20 b20Var2, b20 b20Var3, b20 b20Var4, b20 b20Var5, b20 b20Var6, int i) {
        super(context, nvbVar, k00Var, b20Var, null, b20Var2, b20Var3, b20Var4, b20Var5, b20Var6);
        this.K0 = r00Var;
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
        return ul.M(this.J0);
    }

    @Override
    public final float getRealHeight() {
        return ul.M(this.J0);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        o00 o00Var = this.K0.T1;
        if (o00Var != null) {
            o00Var.invalidate();
        }
    }

    @Override
    public final void k(int i) {
        this.K0.T1.setRibbonColor(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = ul.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
