package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class uua extends oya {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final ava K0;

    public uua(ava avaVar, Context context, trb trbVar, lqa lqaVar, x00 x00Var, x00 x00Var2, x00 x00Var3, x00 x00Var4, x00 x00Var5, x00 x00Var6) {
        super(context, trbVar, lqaVar, x00Var, null, x00Var2, x00Var3, x00Var4, x00Var5, x00Var6);
        this.K0 = avaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override
    public final void d(uxa uxaVar) {
        super.d(uxaVar);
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
        return hl.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return hl.M(315.0f);
    }

    @Override
    public final void k(int i) {
        c81[] c81VarArr;
        ava avaVar = this.K0;
        ImageView imageView = avaVar.i2;
        ImageView imageView2 = avaVar.h2;
        if (imageView2 != null && xrb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && xrb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (c81 c81Var : avaVar.U1) {
            Drawable background = c81Var.getBackground();
            in inVar = (in) c81Var.d;
            if (xrb.F1(background, i, false)) {
                c81Var.invalidate();
            }
            int f = fn2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (inVar.getSizeableBackground() instanceof fya) {
                ((fya) inVar.getSizeableBackground()).b.setColor(HSVToColor);
                inVar.invalidate();
            } else if (xrb.F1(inVar.getSizeableBackground(), HSVToColor, false)) {
                inVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = hl.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
