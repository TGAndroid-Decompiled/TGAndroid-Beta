package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class irb extends kua {
    public final uo3 T;
    public final grb U;

    public irb(Context context, grb grbVar) {
        super(context, null);
        this.U = grbVar;
        this.T = new uo3((byte) 8);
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
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, ul.M(45.0f), getHeight());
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.q.x, 1073741824);
        grb grbVar = this.U;
        grbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), grbVar.getMeasuredHeight() + ul.M(24.0f));
    }
}
