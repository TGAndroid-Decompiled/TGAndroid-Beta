package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class tn9 extends View implements tie {
    public final wie a;
    public final Paint b;
    public nm0 c;

    public tn9(Context context, wie wieVar) {
        super(context);
        this.b = new Paint();
        this.a = wieVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.ol));
    }

    public nm0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, nm.M(6.0f), getMeasuredWidth(), nm.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(aje.u0(aje.ol, this.a));
    }
}
