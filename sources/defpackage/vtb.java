package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class vtb extends nwa {
    public final lp3 U;
    public final ttb V;

    public vtb(Context context, ttb ttbVar) {
        super(context, null);
        this.V = ttbVar;
        this.U = new lp3((byte) 8);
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
        if (view == this.V) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.save();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, bm.M(45.0f), getHeight());
            this.U.q(canvas, rectF, 0, 1.0f);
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
        ttb ttbVar = this.V;
        ttbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), ttbVar.getMeasuredHeight() + bm.M(24.0f));
    }
}
