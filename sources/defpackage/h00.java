package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;
public final class h00 extends i2b {
    Path H0;
    public final float[] I0;
    public final j00 J0;

    public h00(j00 j00Var, Context context, nvb nvbVar, zz zzVar, b20 b20Var, b20 b20Var2, b20 b20Var3, b20 b20Var4, b20 b20Var5, b20 b20Var6) {
        super(context, nvbVar, zzVar, b20Var, null, b20Var2, b20Var3, b20Var4, b20Var5, b20Var6);
        this.J0 = j00Var;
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
        return ul.M(288.0f);
    }

    @Override
    public final float getRealHeight() {
        return ul.M(288.0f);
    }

    @Override
    public final void k(int i) {
        TextView textView = this.J0.S1;
        if (textView != null && svb.H1(textView.getBackground(), i, false)) {
            textView.invalidate();
        }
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
