package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class um9 extends View implements kvb {
    public final nvb a;
    public final Paint b;
    public ql0 c;

    public um9(Context context, nvb nvbVar) {
        super(context);
        this.b = new Paint();
        this.a = nvbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.ul));
    }

    public ql0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, ul.M(6.0f), getMeasuredWidth(), ul.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(svb.w0(svb.ul, this.a));
    }
}
