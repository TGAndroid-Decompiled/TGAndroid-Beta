package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class mp9 extends View implements rle {
    public final ule a;
    public final Paint b;
    public nm0 c;

    public mp9(Context context, ule uleVar) {
        super(context);
        this.b = new Paint();
        this.a = uleVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ol));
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
        this.b.setColor(yle.u0(yle.ol, this.a));
    }
}
