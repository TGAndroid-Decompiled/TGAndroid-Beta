package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class smb extends rpa {
    public final wn3 m0;
    public final wqb n0;
    public final qmb o0;

    public smb(Context context, wqb wqbVar, qmb qmbVar) {
        super(context, null);
        this.n0 = wqbVar;
        this.o0 = qmbVar;
        this.m0 = new wn3((byte) 8);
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
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, hm.L(45.0f), getHeight());
            this.m0.r(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final wqb getResourceProvider() {
        return this.n0;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hm.q.x, 1073741824);
        qmb qmbVar = this.o0;
        qmbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), qmbVar.getMeasuredHeight() + hm.L(24.0f));
    }
}
