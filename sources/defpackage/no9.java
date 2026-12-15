package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class no9 extends View implements vxb {
    public final yxb a;
    public final Paint b;
    public wl0 c;

    public no9(Context context, yxb yxbVar) {
        super(context);
        this.b = new Paint();
        this.a = yxbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.ol));
    }

    public wl0 getRow() {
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
        this.b.setColor(cyb.u0(cyb.ol, this.a));
    }
}
