package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;
public final class cz extends oya {
    Path H0;
    public final float[] I0;
    public final ez J0;

    public cz(ez ezVar, Context context, trb trbVar, uy uyVar, x00 x00Var, x00 x00Var2, x00 x00Var3, x00 x00Var4, x00 x00Var5, x00 x00Var6) {
        super(context, trbVar, uyVar, x00Var, null, x00Var2, x00Var3, x00Var4, x00Var5, x00Var6);
        this.J0 = ezVar;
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
        return hl.M(288.0f);
    }

    @Override
    public final float getRealHeight() {
        return hl.M(288.0f);
    }

    @Override
    public final void k(int i) {
        TextView textView = this.J0.W1;
        if (textView != null && xrb.F1(textView.getBackground(), i, false)) {
            textView.invalidate();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = hl.M(12.0f);
        float[] fArr = this.I0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.H0.rewind();
        this.H0.addRoundRect(0.0f, 0.0f, i, i2, this.I0, Path.Direction.CW);
    }
}
