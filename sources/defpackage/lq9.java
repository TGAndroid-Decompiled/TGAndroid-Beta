package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class lq9 extends View implements h0c {
    public final k0c a;
    public final Paint b;
    public vl0 c;

    public lq9(Context context, k0c k0cVar) {
        super(context);
        this.b = new Paint();
        this.a = k0cVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.ol));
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
        this.b.setColor(p0c.u0(p0c.ol, this.a));
    }
}
