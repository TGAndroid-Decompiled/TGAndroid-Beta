package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class bza extends y2b {
    public final float[] L0;
    Path M0;
    public final float[] N0;
    public final gza O0;

    public bza(gza gzaVar, Context context, wie wieVar, zya zyaVar, z20 z20Var, z20 z20Var2, z20 z20Var3, z20 z20Var4, z20 z20Var5, z20 z20Var6) {
        super(context, wieVar, zyaVar, z20Var, null, z20Var2, z20Var3, z20Var4, z20Var5, z20Var6);
        this.O0 = gzaVar;
        this.L0 = new float[3];
        this.M0 = new Path();
        this.N0 = new float[8];
    }

    @Override
    public final void d(e2b e2bVar) {
        super.d(e2bVar);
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
        return nm.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return nm.M(315.0f);
    }

    @Override
    public final void k(int i) {
        u91[] u91VarArr;
        gza gzaVar = this.O0;
        ImageView imageView = gzaVar.h2;
        ImageView imageView2 = gzaVar.g2;
        if (imageView2 != null && aje.G1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && aje.G1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (u91 u91Var : gzaVar.T1) {
            Drawable background = u91Var.getBackground();
            vo voVar = (vo) u91Var.d;
            if (aje.G1(background, i, false)) {
                u91Var.invalidate();
            }
            int f = ro2.f(0.33f, i, -1);
            float[] fArr = this.L0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (voVar.getSizeableBackground() instanceof p2b) {
                ((p2b) voVar.getSizeableBackground()).b.setColor(HSVToColor);
                voVar.invalidate();
            } else if (aje.G1(voVar.getSizeableBackground(), HSVToColor, false)) {
                voVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = nm.M(12.0f);
        float[] fArr = this.N0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.M0.rewind();
        this.M0.addRoundRect(0.0f, 0.0f, i, i2, this.N0, Path.Direction.CW);
    }
}
