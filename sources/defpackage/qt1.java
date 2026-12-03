package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class qt1 extends bf0 {
    public final fva H;
    private Path I;
    public final float[] J;

    public qt1(Activity activity) {
        super(activity);
        this.H = new fva();
        this.I = new Path();
        this.J = new float[8];
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            int[] iArr = this.a.X0;
            float f = iArr[0];
            float[] fArr = this.J;
            fArr[1] = f;
            fArr[0] = f;
            float f2 = iArr[1];
            fArr[3] = f2;
            fArr[2] = f2;
            float f3 = iArr[2];
            fArr[5] = f3;
            fArr[4] = f3;
            float f4 = iArr[3];
            fArr[7] = f4;
            fArr[6] = f4;
            this.I.rewind();
            this.I.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.I);
            int o = mo2.o(-1, 82);
            fva fvaVar = this.H;
            fvaVar.i(o);
            fvaVar.setBounds(0, 0, getWidth(), getHeight());
            fvaVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
