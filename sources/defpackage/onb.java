package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class onb extends rqa {
    public final cn3 m0;
    public final trb n0;
    public final mnb o0;

    public onb(Context context, trb trbVar, mnb mnbVar) {
        super(context, null);
        this.n0 = trbVar;
        this.o0 = mnbVar;
        this.m0 = new cn3((byte) 8);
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
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, hl.M(45.0f), getHeight());
            this.m0.r(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final trb getResourceProvider() {
        return this.n0;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.q.x, 1073741824);
        mnb mnbVar = this.o0;
        mnbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), mnbVar.getMeasuredHeight() + hl.M(24.0f));
    }
}
