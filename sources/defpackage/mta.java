package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class mta extends gxa {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final sta K0;

    public mta(sta staVar, Context context, kqb kqbVar, epa epaVar, x00 x00Var, x00 x00Var2, x00 x00Var3, x00 x00Var4, x00 x00Var5, x00 x00Var6) {
        super(context, kqbVar, epaVar, x00Var, null, x00Var2, x00Var3, x00Var4, x00Var5, x00Var6);
        this.K0 = staVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override
    public final void d(mwa mwaVar) {
        super.d(mwaVar);
        this.K0.d1(true);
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
        return gl.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return gl.M(315.0f);
    }

    @Override
    public final void k(int i) {
        c81[] c81VarArr;
        sta staVar = this.K0;
        ImageView imageView = staVar.i2;
        ImageView imageView2 = staVar.h2;
        if (imageView2 != null && pqb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && pqb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (c81 c81Var : staVar.U1) {
            Drawable background = c81Var.getBackground();
            hn hnVar = (hn) c81Var.d;
            if (pqb.F1(background, i, false)) {
                c81Var.invalidate();
            }
            int f = en2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (hnVar.getSizeableBackground() instanceof xwa) {
                ((xwa) hnVar.getSizeableBackground()).b.setColor(HSVToColor);
                hnVar.invalidate();
            } else if (pqb.F1(hnVar.getSizeableBackground(), HSVToColor, false)) {
                hnVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = gl.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
