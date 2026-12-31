package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class us1 extends wf0 {
    public final ssa K;
    private Path L;
    public final float[] M;

    public us1(Activity activity) {
        super(activity);
        this.K = new ssa();
        this.L = new Path();
        this.M = new float[8];
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.r) {
            canvas.save();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            int[] iArr = this.a.a1;
            float f = iArr[0];
            float[] fArr = this.M;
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
            this.L.rewind();
            this.L.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.L);
            int p = en2.p(-1, 82);
            ssa ssaVar = this.K;
            ssaVar.h(p);
            ssaVar.setBounds(0, 0, getWidth(), getHeight());
            ssaVar.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }
}
