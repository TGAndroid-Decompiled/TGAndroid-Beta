package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class on9 extends View implements fwb {
    public final iwb a;
    public final Paint b;
    public vl0 c;

    public on9(Context context, iwb iwbVar) {
        super(context);
        this.b = new Paint();
        this.a = iwbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.ul));
    }

    public vl0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, bm.M(6.0f), getMeasuredWidth(), bm.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(nwb.w0(nwb.ul, this.a));
    }
}
