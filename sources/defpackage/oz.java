package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;
public final class oz extends sza {
    Path H0;
    public final float[] I0;
    public final qz J0;

    public oz(qz qzVar, Context context, ysb ysbVar, gz gzVar, i10 i10Var, i10 i10Var2, i10 i10Var3, i10 i10Var4, i10 i10Var5, i10 i10Var6) {
        super(context, ysbVar, gzVar, i10Var, null, i10Var2, i10Var3, i10Var4, i10Var5, i10Var6);
        this.J0 = qzVar;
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
    public final int getFinalHeight() {
        return gl.M(288.0f);
    }

    @Override
    public final float getRealHeight() {
        return gl.M(288.0f);
    }

    @Override
    public final void k(int i) {
        TextView textView = this.J0.S1;
        if (textView != null && ctb.F1(textView.getBackground(), i, false)) {
            textView.invalidate();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = gl.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
