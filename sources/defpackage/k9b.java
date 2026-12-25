package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class k9b extends jdb {
    public final float[] L0;
    Path M0;
    public final float[] N0;
    public final q9b O0;

    public k9b(q9b q9bVar, Context context, z6c z6cVar, kia kiaVar, q30 q30Var, q30 q30Var2, q30 q30Var3, q30 q30Var4, q30 q30Var5, q30 q30Var6) {
        super(context, z6cVar, kiaVar, q30Var, null, q30Var2, q30Var3, q30Var4, q30Var5, q30Var6);
        this.O0 = q9bVar;
        this.L0 = new float[3];
        this.M0 = new Path();
        this.N0 = new float[8];
    }

    @Override
    public final void d(pcb pcbVar) {
        super.d(pcbVar);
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
        db1[] db1VarArr;
        q9b q9bVar = this.O0;
        ImageView imageView = q9bVar.h2;
        ImageView imageView2 = q9bVar.g2;
        if (imageView2 != null && d7c.G1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && d7c.G1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (db1 db1Var : q9bVar.T1) {
            Drawable background = db1Var.getBackground();
            kp kpVar = (kp) db1Var.d;
            if (d7c.G1(background, i, false)) {
                db1Var.invalidate();
            }
            int f = mr2.f(0.33f, i, -1);
            float[] fArr = this.L0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (kpVar.getSizeableBackground() instanceof adb) {
                ((adb) kpVar.getSizeableBackground()).b.setColor(HSVToColor);
                kpVar.invalidate();
            } else if (d7c.G1(kpVar.getSizeableBackground(), HSVToColor, false)) {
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
