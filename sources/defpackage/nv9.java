package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class nv9 extends View implements c6c {
    public final f6c a;
    public final Paint b;
    public mm0 c;

    public nv9(Context context, f6c f6cVar) {
        super(context);
        this.b = new Paint();
        this.a = f6cVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.ol));
    }

    public mm0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, cm.M(6.0f), getMeasuredWidth(), cm.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(j6c.u0(j6c.ol, this.a));
    }
}
