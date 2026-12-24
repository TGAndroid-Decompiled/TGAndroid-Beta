package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class a4c extends i6b {
    public final b73 a0;
    public final y3c b0;

    public a4c(Context context, y3c y3cVar) {
        super(context, null);
        this.b0 = y3cVar;
        this.a0 = new b73((byte) 13);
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
        if (view == this.b0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.save();
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, cn.M(45.0f), getHeight());
            this.a0.l(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.q.x, 1073741824);
        y3c y3cVar = this.b0;
        y3cVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), y3cVar.getMeasuredHeight() + cn.M(24.0f));
    }
}
