package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class vta extends oxa {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final bua K0;

    public vta(bua buaVar, Context context, wqb wqbVar, mma mmaVar, x10 x10Var, x10 x10Var2, x10 x10Var3, x10 x10Var4, x10 x10Var5, x10 x10Var6) {
        super(context, wqbVar, mmaVar, x10Var, null, x10Var2, x10Var3, x10Var4, x10Var5, x10Var6);
        this.K0 = buaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override
    public final void d(uwa uwaVar) {
        super.d(uwaVar);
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
        return hm.L(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return hm.L(315.0f);
    }

    @Override
    public final void k(int i) {
        d91[] d91VarArr;
        bua buaVar = this.K0;
        ImageView imageView = buaVar.i2;
        ImageView imageView2 = buaVar.h2;
        if (imageView2 != null && brb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && brb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (d91 d91Var : buaVar.U1) {
            Drawable background = d91Var.getBackground();
            jo joVar = (jo) d91Var.d;
            if (brb.F1(background, i, false)) {
                d91Var.invalidate();
            }
            int f = co2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (joVar.getSizeableBackground() instanceof fxa) {
                ((fxa) joVar.getSizeableBackground()).b.setColor(HSVToColor);
                joVar.invalidate();
            } else if (brb.F1(joVar.getSizeableBackground(), HSVToColor, false)) {
                joVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float L = hm.L(12.0f);
        float[] fArr = this.J0;
        fArr[3] = L;
        fArr[2] = L;
        fArr[1] = L;
        fArr[0] = L;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
