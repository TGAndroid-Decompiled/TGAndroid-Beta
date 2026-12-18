package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class n8b extends lcb {
    public final float[] L0;
    Path M0;
    public final float[] N0;
    public final t8b O0;

    public n8b(t8b t8bVar, Context context, f6c f6cVar, cla claVar, p20 p20Var, p20 p20Var2, p20 p20Var3, p20 p20Var4, p20 p20Var5, p20 p20Var6) {
        super(context, f6cVar, claVar, p20Var, null, p20Var2, p20Var3, p20Var4, p20Var5, p20Var6);
        this.O0 = t8bVar;
        this.L0 = new float[3];
        this.M0 = new Path();
        this.N0 = new float[8];
    }

    @Override
    public final void d(rbb rbbVar) {
        super.d(rbbVar);
        this.O0.X0(true);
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
        return cm.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return cm.M(315.0f);
    }

    @Override
    public final void k(int i) {
        ga1[] ga1VarArr;
        t8b t8bVar = this.O0;
        ImageView imageView = t8bVar.h2;
        ImageView imageView2 = t8bVar.g2;
        if (imageView2 != null && j6c.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && j6c.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (ga1 ga1Var : t8bVar.T1) {
            Drawable background = ga1Var.getBackground();
            ko koVar = (ko) ga1Var.d;
            if (j6c.F1(background, i, false)) {
                ga1Var.invalidate();
            }
            int f = lq2.f(0.33f, i, -1);
            float[] fArr = this.L0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (koVar.getSizeableBackground() instanceof ccb) {
                ((ccb) koVar.getSizeableBackground()).b.setColor(HSVToColor);
                koVar.invalidate();
            } else if (j6c.F1(koVar.getSizeableBackground(), HSVToColor, false)) {
                koVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = cm.M(12.0f);
        float[] fArr = this.N0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.M0.rewind();
        this.M0.addRoundRect(0.0f, 0.0f, i, i2, this.N0, Path.Direction.CW);
    }
}
