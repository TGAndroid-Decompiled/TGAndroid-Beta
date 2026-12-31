package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class dua extends vxa {
    public final float[] L0;
    Path M0;
    public final float[] N0;
    public final iua O0;

    public dua(iua iuaVar, Context context, wue wueVar, d5a d5aVar, u20 u20Var, u20 u20Var2, u20 u20Var3, u20 u20Var4, u20 u20Var5, u20 u20Var6) {
        super(context, wueVar, d5aVar, u20Var, null, u20Var2, u20Var3, u20Var4, u20Var5, u20Var6);
        this.O0 = iuaVar;
        this.L0 = new float[3];
        this.M0 = new Path();
        this.N0 = new float[8];
    }

    @Override
    public final void d(cxa cxaVar) {
        super.d(cxaVar);
        this.O0.Y0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.M0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final int getFinalHeight() {
        return pm.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return pm.M(315.0f);
    }

    @Override
    public final void k(int i) {
        b10[] b10VarArr;
        iua iuaVar = this.O0;
        ImageView imageView = iuaVar.h2;
        ImageView imageView2 = iuaVar.g2;
        if (imageView2 != null && ave.G1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && ave.G1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (b10 b10Var : iuaVar.T1) {
            Drawable background = b10Var.getBackground();
            xo xoVar = (xo) b10Var.d;
            if (ave.G1(background, i, false)) {
                b10Var.invalidate();
            }
            int f = en2.f(0.33f, i, -1);
            float[] fArr = this.L0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (xoVar.getSizeableBackground() instanceof mxa) {
                ((mxa) xoVar.getSizeableBackground()).b.setColor(HSVToColor);
                xoVar.invalidate();
            } else if (ave.G1(xoVar.getSizeableBackground(), HSVToColor, false)) {
                xoVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pm.M(12.0f);
        float[] fArr = this.N0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.M0.rewind();
        this.M0.addRoundRect(0.0f, 0.0f, i, i2, this.N0, Path.Direction.CW);
    }
}
