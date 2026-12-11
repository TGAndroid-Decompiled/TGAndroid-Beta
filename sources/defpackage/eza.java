package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class eza extends z2b {
    public final float[] I0;
    Path J0;
    public final float[] K0;
    public final kza L0;

    public eza(kza kzaVar, Context context, ewb ewbVar, jia jiaVar, f20 f20Var, f20 f20Var2, f20 f20Var3, f20 f20Var4, f20 f20Var5, f20 f20Var6) {
        super(context, ewbVar, jiaVar, f20Var, null, f20Var2, f20Var3, f20Var4, f20Var5, f20Var6);
        this.L0 = kzaVar;
        this.I0 = new float[3];
        this.J0 = new Path();
        this.K0 = new float[8];
    }

    @Override
    public final void d(e2b e2bVar) {
        super.d(e2bVar);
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
        return am.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return am.M(315.0f);
    }

    @Override
    public final void k(int i) {
        m91[] m91VarArr;
        kza kzaVar = this.L0;
        ImageView imageView = kzaVar.e2;
        ImageView imageView2 = kzaVar.d2;
        if (imageView2 != null && jwb.H1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && jwb.H1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (m91 m91Var : kzaVar.Q1) {
            Drawable background = m91Var.getBackground();
            io ioVar = (io) m91Var.d;
            if (jwb.H1(background, i, false)) {
                m91Var.invalidate();
            }
            int f = vo2.f(0.33f, i, -1);
            float[] fArr = this.I0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (ioVar.getSizeableBackground() instanceof p2b) {
                ((p2b) ioVar.getSizeableBackground()).b.setColor(HSVToColor);
                ioVar.invalidate();
            } else if (jwb.H1(ioVar.getSizeableBackground(), HSVToColor, false)) {
                ioVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = am.M(12.0f);
        float[] fArr = this.K0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.J0.rewind();
        this.J0.addRoundRect(0.0f, 0.0f, i, i2, this.K0, Path.Direction.CW);
    }
}
