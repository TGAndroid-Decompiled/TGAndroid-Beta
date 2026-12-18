package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;
public final class t00 extends lcb {
    Path L0;
    public final float[] M0;
    public final v00 N0;

    public t00(v00 v00Var, Context context, f6c f6cVar, l00 l00Var, p20 p20Var, p20 p20Var2, p20 p20Var3, p20 p20Var4, p20 p20Var5, p20 p20Var6) {
        super(context, f6cVar, l00Var, p20Var, null, p20Var2, p20Var3, p20Var4, p20Var5, p20Var6);
        this.N0 = v00Var;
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
    public final int getFinalHeight() {
        return cm.M(288.0f);
    }

    @Override
    public final float getRealHeight() {
        return cm.M(288.0f);
    }

    @Override
    public final void k(int i) {
        TextView textView = this.N0.V1;
        if (textView != null && j6c.F1(textView.getBackground(), i, false)) {
            textView.invalidate();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = cm.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
