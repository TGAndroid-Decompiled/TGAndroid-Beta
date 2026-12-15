package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class o0b extends l4b {
    public final float[] I0;
    Path J0;
    public final float[] K0;
    public final u0b L0;

    public o0b(u0b u0bVar, Context context, rxb rxbVar, wea weaVar, f20 f20Var, f20 f20Var2, f20 f20Var3, f20 f20Var4, f20 f20Var5, f20 f20Var6) {
        super(context, rxbVar, weaVar, f20Var, null, f20Var2, f20Var3, f20Var4, f20Var5, f20Var6);
        this.L0 = u0bVar;
        this.I0 = new float[3];
        this.J0 = new Path();
        this.K0 = new float[8];
    }

    @Override
    public final void d(q3b q3bVar) {
        super.d(q3bVar);
        this.L0.X0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.J0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final int getFinalHeight() {
        return bm.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return bm.M(315.0f);
    }

    @Override
    public final void k(int i) {
        p91[] p91VarArr;
        u0b u0bVar = this.L0;
        ImageView imageView = u0bVar.e2;
        ImageView imageView2 = u0bVar.d2;
        if (imageView2 != null && vxb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && vxb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (p91 p91Var : u0bVar.Q1) {
            Drawable background = p91Var.getBackground();
            jo joVar = (jo) p91Var.d;
            if (vxb.F1(background, i, false)) {
                p91Var.invalidate();
            }
            int f = hp2.f(0.33f, i, -1);
            float[] fArr = this.I0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (joVar.getSizeableBackground() instanceof b4b) {
                ((b4b) joVar.getSizeableBackground()).b.setColor(HSVToColor);
                joVar.invalidate();
            } else if (vxb.F1(joVar.getSizeableBackground(), HSVToColor, false)) {
                joVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = bm.M(12.0f);
        float[] fArr = this.K0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.J0.rewind();
        this.J0.addRoundRect(0.0f, 0.0f, i, i2, this.K0, Path.Direction.CW);
    }
}
