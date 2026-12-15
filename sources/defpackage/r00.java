package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class r00 extends p4b {
    Path I0;
    public final float[] J0;
    public final short K0;
    public final w00 L0;

    public r00(w00 w00Var, Context context, ayb aybVar, uz uzVar, f20 f20Var, f20 f20Var2, f20 f20Var3, f20 f20Var4, f20 f20Var5, f20 f20Var6, int i) {
        super(context, aybVar, uzVar, f20Var, null, f20Var2, f20Var3, f20Var4, f20Var5, f20Var6);
        this.L0 = w00Var;
        this.K0 = i;
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.I0);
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
        return bm.M(this.K0);
    }

    @Override
    public final float getRealHeight() {
        return bm.M(this.K0);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        t00 t00Var = this.L0.T1;
        if (t00Var != null) {
            t00Var.invalidate();
        }
    }

    @Override
    public final void k(int i) {
        this.L0.T1.setRibbonColor(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = bm.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
