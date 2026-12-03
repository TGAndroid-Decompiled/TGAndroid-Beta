package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class npb extends osa {
    public final no3 q0;
    public final rtb r0;
    public final lpb s0;

    public npb(Context context, rtb rtbVar, lpb lpbVar) {
        super(context, null);
        this.r0 = rtbVar;
        this.s0 = lpbVar;
        this.q0 = new no3((byte) 8);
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
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, ol.M(45.0f), getHeight());
            this.q0.r(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final rtb getResourceProvider() {
        return this.r0;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.q.x, 1073741824);
        lpb lpbVar = this.s0;
        lpbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), lpbVar.getMeasuredHeight() + ol.M(24.0f));
    }
}
