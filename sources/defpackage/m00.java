package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;
public final class m00 extends z2b {
    Path I0;
    public final float[] J0;
    public final o00 K0;

    public m00(o00 o00Var, Context context, ewb ewbVar, e00 e00Var, f20 f20Var, f20 f20Var2, f20 f20Var3, f20 f20Var4, f20 f20Var5, f20 f20Var6) {
        super(context, ewbVar, e00Var, f20Var, null, f20Var2, f20Var3, f20Var4, f20Var5, f20Var6);
        this.K0 = o00Var;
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
    public final int getFinalHeight() {
        return am.M(288.0f);
    }

    @Override
    public final float getRealHeight() {
        return am.M(288.0f);
    }

    @Override
    public final void k(int i) {
        TextView textView = this.K0.S1;
        if (textView != null && jwb.H1(textView.getBackground(), i, false)) {
            textView.invalidate();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = am.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
