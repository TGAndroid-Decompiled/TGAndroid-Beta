package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class ot1 extends mf0 {
    public final d1b H;
    private Path I;
    public final float[] J;

    public ot1(Activity activity) {
        super(activity);
        this.H = new d1b();
        this.I = new Path();
        this.J = new float[8];
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = bm.P;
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
            int p = fp2.p(-1, 82);
            d1b d1bVar = this.H;
            d1bVar.h(p);
            d1bVar.setBounds(0, 0, getWidth(), getHeight());
            d1bVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
