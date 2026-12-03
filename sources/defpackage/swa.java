package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class swa extends m0b {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final ywa K0;

    public swa(ywa ywaVar, Context context, stb stbVar, doa doaVar, w10 w10Var, w10 w10Var2, w10 w10Var3, w10 w10Var4, w10 w10Var5, w10 w10Var6) {
        super(context, stbVar, doaVar, w10Var, null, w10Var2, w10Var3, w10Var4, w10Var5, w10Var6);
        this.K0 = ywaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override
    public final void d(sza szaVar) {
        super.d(szaVar);
        this.K0.X0(true);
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
        return pl.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return pl.M(315.0f);
    }

    @Override
    public final void k(int i) {
        b91[] b91VarArr;
        ywa ywaVar = this.K0;
        ImageView imageView = ywaVar.e2;
        ImageView imageView2 = ywaVar.d2;
        if (imageView2 != null && wtb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && wtb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (b91 b91Var : ywaVar.Q1) {
            Drawable background = b91Var.getBackground();
            vn vnVar = (vn) b91Var.d;
            if (wtb.F1(background, i, false)) {
                b91Var.invalidate();
            }
            int f = mo2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (vnVar.getSizeableBackground() instanceof d0b) {
                ((d0b) vnVar.getSizeableBackground()).b.setColor(HSVToColor);
                vnVar.invalidate();
            } else if (wtb.F1(vnVar.getSizeableBackground(), HSVToColor, false)) {
                vnVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pl.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
