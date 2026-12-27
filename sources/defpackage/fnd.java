package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class fnd extends b6b {
    public final t63 a0;
    public final dnd b0;

    public fnd(Context context, dnd dndVar) {
        super(context, null);
        this.b0 = dndVar;
        this.a0 = new t63((byte) 13);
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
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, an.M(45.0f), getHeight());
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.q.x, 1073741824);
        dnd dndVar = this.b0;
        dndVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), dndVar.getMeasuredHeight() + an.M(24.0f));
    }
}
