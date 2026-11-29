package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class tk8 extends bd2 {
    private final Path Md;
    public final Paint Nd;
    public final byte[] Od;
    public final int Pd;
    public final int Qd;
    public final vk8 Rd;

    public tk8(vk8 vk8Var, Context context, int i, wqb wqbVar, byte[] bArr, int i2, int i3) {
        super(context, i, false, null, wqbVar);
        this.Rd = vk8Var;
        this.Od = bArr;
        this.Pd = i2;
        this.Qd = i3;
        this.Md = new Path();
        this.Nd = new Paint(1);
    }

    @Override
    public final void j1(Canvas canvas) {
        this.S4 = 0;
        this.T4 = this.Q4.size() - 1;
        this.U4 = (-hm.L(7.0f)) * this.Rd.E;
        super.j1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        int Y1 = Y1(this.Od);
        float X1 = X1(Y1);
        float W1 = W1(Y1);
        RectF rectF = hm.P;
        rectF.set(getPollButtonsLeft(), X1, getPollButtonsRight(), W1);
        float f2 = rectF.top;
        float L = hm.L(3.0f);
        vk8 vk8Var = this.Rd;
        if (vk8Var.W) {
            f = -hm.L(3.0f);
        } else {
            f = 0.0f;
        }
        rectF.top = hm.R1(L, f, vk8Var.E) + f2;
        float f3 = rectF.bottom;
        boolean z = vk8Var.W;
        float L2 = hm.L(3.0f);
        if (!z) {
            L2 = hm.R1(L2, 0.0f, vk8Var.E);
        }
        rectF.bottom = f3 + L2;
        this.Md.rewind();
        this.Md.addRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), Path.Direction.CW);
        Paint paint = this.Nd;
        paint.setColor(0);
        paint.setShadowLayer(hm.L(2.0f), 0.0f, hm.L(0.66f), brb.p1(vk8Var.E * 0.2f, -16777216));
        canvas.drawRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), paint);
        canvas.clipPath(this.Md);
        d1(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Pd, this.Qd);
    }

    @Override
    public final void setPressed(boolean z) {
    }
}
