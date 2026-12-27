package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class cab extends ceb {
    public final float[] L0;
    Path M0;
    public final float[] N0;
    public final iab O0;

    public cab(iab iabVar, Context context, krd krdVar, yja yjaVar, o30 o30Var, o30 o30Var2, o30 o30Var3, o30 o30Var4, o30 o30Var5, o30 o30Var6) {
        super(context, krdVar, yjaVar, o30Var, null, o30Var2, o30Var3, o30Var4, o30Var5, o30Var6);
        this.O0 = iabVar;
        this.L0 = new float[3];
        this.M0 = new Path();
        this.N0 = new float[8];
    }

    @Override
    public final void d(idb idbVar) {
        super.d(idbVar);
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
        return an.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return an.M(315.0f);
    }

    @Override
    public final void k(int i) {
        za1[] za1VarArr;
        iab iabVar = this.O0;
        ImageView imageView = iabVar.h2;
        ImageView imageView2 = iabVar.g2;
        if (imageView2 != null && ord.G1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && ord.G1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (za1 za1Var : iabVar.T1) {
            Drawable background = za1Var.getBackground();
            ip ipVar = (ip) za1Var.d;
            if (ord.G1(background, i, false)) {
                za1Var.invalidate();
            }
            int f = gr2.f(0.33f, i, -1);
            float[] fArr = this.L0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (ipVar.getSizeableBackground() instanceof tdb) {
                ((tdb) ipVar.getSizeableBackground()).b.setColor(HSVToColor);
                ipVar.invalidate();
            } else if (ord.G1(ipVar.getSizeableBackground(), HSVToColor, false)) {
                ipVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = an.M(12.0f);
        float[] fArr = this.N0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.M0.rewind();
        this.M0.addRoundRect(0.0f, 0.0f, i, i2, this.N0, Path.Direction.CW);
    }
}
