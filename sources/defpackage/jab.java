package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class jab extends ieb {
    public final float[] L0;
    Path M0;
    public final float[] N0;
    public final pab O0;

    public jab(pab pabVar, Context context, h8c h8cVar, fka fkaVar, q30 q30Var, q30 q30Var2, q30 q30Var3, q30 q30Var4, q30 q30Var5, q30 q30Var6) {
        super(context, h8cVar, fkaVar, q30Var, null, q30Var2, q30Var3, q30Var4, q30Var5, q30Var6);
        this.O0 = pabVar;
        this.L0 = new float[3];
        this.M0 = new Path();
        this.N0 = new float[8];
    }

    @Override
    public final void d(odb odbVar) {
        super.d(odbVar);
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
        return cn.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return cn.M(315.0f);
    }

    @Override
    public final void k(int i) {
        fb1[] fb1VarArr;
        pab pabVar = this.O0;
        ImageView imageView = pabVar.h2;
        ImageView imageView2 = pabVar.g2;
        if (imageView2 != null && l8c.G1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && l8c.G1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (fb1 fb1Var : pabVar.T1) {
            Drawable background = fb1Var.getBackground();
            kp kpVar = (kp) fb1Var.d;
            if (l8c.G1(background, i, false)) {
                fb1Var.invalidate();
            }
            int f = or2.f(0.33f, i, -1);
            float[] fArr = this.L0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (kpVar.getSizeableBackground() instanceof zdb) {
                ((zdb) kpVar.getSizeableBackground()).b.setColor(HSVToColor);
                kpVar.invalidate();
            } else if (l8c.G1(kpVar.getSizeableBackground(), HSVToColor, false)) {
                kpVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = cn.M(12.0f);
        float[] fArr = this.N0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.M0.rewind();
        this.M0.addRoundRect(0.0f, 0.0f, i, i2, this.N0, Path.Direction.CW);
    }
}
