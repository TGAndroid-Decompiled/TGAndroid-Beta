package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class dsb extends hva {
    public final xo3 T;
    public final bsb U;

    public dsb(Context context, bsb bsbVar) {
        super(context, null);
        this.U = bsbVar;
        this.T = new xo3((byte) 8);
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.save();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, bm.M(45.0f), getHeight());
            this.T.r(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824);
        bsb bsbVar = this.U;
        bsbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), bsbVar.getMeasuredHeight() + bm.M(24.0f));
    }
}
