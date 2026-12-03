package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class opb extends psa {
    public final oo3 q0;
    public final stb r0;
    public final mpb s0;

    public opb(Context context, stb stbVar, mpb mpbVar) {
        super(context, null);
        this.r0 = stbVar;
        this.s0 = mpbVar;
        this.q0 = new oo3((byte) 8);
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.s0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.save();
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, pl.M(45.0f), getHeight());
            this.q0.r(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final stb getResourceProvider() {
        return this.r0;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.q.x, 1073741824);
        mpb mpbVar = this.s0;
        mpbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), mpbVar.getMeasuredHeight() + pl.M(24.0f));
    }
}
