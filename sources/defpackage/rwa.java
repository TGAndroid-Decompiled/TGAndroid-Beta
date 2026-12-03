package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class rwa extends l0b {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final xwa K0;

    public rwa(xwa xwaVar, Context context, rtb rtbVar, eoa eoaVar, v10 v10Var, v10 v10Var2, v10 v10Var3, v10 v10Var4, v10 v10Var5, v10 v10Var6) {
        super(context, rtbVar, eoaVar, v10Var, null, v10Var2, v10Var3, v10Var4, v10Var5, v10Var6);
        this.K0 = xwaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override
    public final void d(rza rzaVar) {
        super.d(rzaVar);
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
        return ol.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return ol.M(315.0f);
    }

    @Override
    public final void k(int i) {
        a91[] a91VarArr;
        xwa xwaVar = this.K0;
        ImageView imageView = xwaVar.e2;
        ImageView imageView2 = xwaVar.d2;
        if (imageView2 != null && wtb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && wtb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (a91 a91Var : xwaVar.Q1) {
            Drawable background = a91Var.getBackground();
            un unVar = (un) a91Var.d;
            if (wtb.F1(background, i, false)) {
                a91Var.invalidate();
            }
            int f = lo2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (unVar.getSizeableBackground() instanceof c0b) {
                ((c0b) unVar.getSizeableBackground()).b.setColor(HSVToColor);
                unVar.invalidate();
            } else if (wtb.F1(unVar.getSizeableBackground(), HSVToColor, false)) {
                unVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = ol.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
