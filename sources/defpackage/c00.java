package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;
public final class c00 extends m0b {
    Path H0;
    public final float[] I0;
    public final e00 J0;

    public c00(e00 e00Var, Context context, stb stbVar, uz uzVar, w10 w10Var, w10 w10Var2, w10 w10Var3, w10 w10Var4, w10 w10Var5, w10 w10Var6) {
        super(context, stbVar, uzVar, w10Var, null, w10Var2, w10Var3, w10Var4, w10Var5, w10Var6);
        this.J0 = e00Var;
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
        return pl.M(288.0f);
    }

    @Override
    public final float getRealHeight() {
        return pl.M(288.0f);
    }

    @Override
    public final void k(int i) {
        TextView textView = this.J0.S1;
        if (textView != null && wtb.F1(textView.getBackground(), i, false)) {
            textView.invalidate();
        }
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
