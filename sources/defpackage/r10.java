package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;
public final class r10 extends ceb {
    Path L0;
    public final float[] M0;
    public final t10 N0;

    public r10(t10 t10Var, Context context, krd krdVar, j10 j10Var, o30 o30Var, o30 o30Var2, o30 o30Var3, o30 o30Var4, o30 o30Var5, o30 o30Var6) {
        super(context, krdVar, j10Var, o30Var, null, o30Var2, o30Var3, o30Var4, o30Var5, o30Var6);
        this.N0 = t10Var;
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
        return an.M(288.0f);
    }

    @Override
    public final float getRealHeight() {
        return an.M(288.0f);
    }

    @Override
    public final void k(int i) {
        TextView textView = this.N0.V1;
        if (textView != null && ord.G1(textView.getBackground(), i, false)) {
            textView.invalidate();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = an.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
