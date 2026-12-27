package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class v10 extends ceb {
    Path L0;
    public final float[] M0;
    public final short N0;
    public final a20 O0;

    public v10(a20 a20Var, Context context, krd krdVar, f00 f00Var, o30 o30Var, o30 o30Var2, o30 o30Var3, o30 o30Var4, o30 o30Var5, o30 o30Var6, int i) {
        super(context, krdVar, f00Var, o30Var, null, o30Var2, o30Var3, o30Var4, o30Var5, o30Var6);
        this.O0 = a20Var;
        this.N0 = i;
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
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final int getFinalHeight() {
        return an.M(this.N0);
    }

    @Override
    public final float getRealHeight() {
        return an.M(this.N0);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        x10 x10Var = this.O0.W1;
        if (x10Var != null) {
            x10Var.invalidate();
        }
    }

    @Override
    public final void k(int i) {
        this.O0.W1.setRibbonColor(i);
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
