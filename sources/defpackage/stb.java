package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class stb extends mwa {
    public final lp3 U;
    public final qtb V;

    public stb(Context context, qtb qtbVar) {
        super(context, null);
        this.V = qtbVar;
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
        qtb qtbVar = this.V;
        qtbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), qtbVar.getMeasuredHeight() + bm.M(24.0f));
    }
}
