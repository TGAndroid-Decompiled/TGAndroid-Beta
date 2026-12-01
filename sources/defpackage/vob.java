package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class vob extends wra {
    public final un3 m0;
    public final atb n0;
    public final tob o0;

    public vob(Context context, atb atbVar, tob tobVar) {
        super(context, null);
        this.n0 = atbVar;
        this.o0 = tobVar;
        this.m0 = new un3((byte) 8);
    }

    @Override
    public final boolean O() {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.o0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.save();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, gl.M(45.0f), getHeight());
            this.m0.s(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final atb getResourceProvider() {
        return this.n0;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824);
        tob tobVar = this.o0;
        tobVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), tobVar.getMeasuredHeight() + gl.M(24.0f));
    }
}
