package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class gmb extends jpa {
    public final zm3 g0;
    public final kqb h0;
    public final emb i0;

    public gmb(Context context, kqb kqbVar, emb embVar) {
        super(context, null);
        this.h0 = kqbVar;
        this.i0 = embVar;
        this.g0 = new zm3((byte) 7);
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
        if (view == this.i0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.save();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, gl.M(45.0f), getHeight());
            this.g0.r(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final kqb getResourceProvider() {
        return this.h0;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824);
        emb embVar = this.i0;
        embVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), embVar.getMeasuredHeight() + gl.M(24.0f));
    }
}
