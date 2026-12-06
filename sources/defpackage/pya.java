package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class pya extends i2b {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final vya K0;

    public pya(vya vyaVar, Context context, nvb nvbVar, kna knaVar, b20 b20Var, b20 b20Var2, b20 b20Var3, b20 b20Var4, b20 b20Var5, b20 b20Var6) {
        super(context, nvbVar, knaVar, b20Var, null, b20Var2, b20Var3, b20Var4, b20Var5, b20Var6);
        this.K0 = vyaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override
    public final void d(o1b o1bVar) {
        super.d(o1bVar);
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
        return ul.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return ul.M(315.0f);
    }

    @Override
    public final void k(int i) {
        g91[] g91VarArr;
        vya vyaVar = this.K0;
        ImageView imageView = vyaVar.e2;
        ImageView imageView2 = vyaVar.d2;
        if (imageView2 != null && svb.H1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && svb.H1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (g91 g91Var : vyaVar.Q1) {
            Drawable background = g91Var.getBackground();
            ao aoVar = (ao) g91Var.d;
            if (svb.H1(background, i, false)) {
                g91Var.invalidate();
            }
            int f = qo2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (aoVar.getSizeableBackground() instanceof z1b) {
                ((z1b) aoVar.getSizeableBackground()).b.setColor(HSVToColor);
                aoVar.invalidate();
            } else if (svb.H1(aoVar.getSizeableBackground(), HSVToColor, false)) {
                aoVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = ul.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
