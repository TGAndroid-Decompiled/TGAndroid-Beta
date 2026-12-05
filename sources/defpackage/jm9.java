package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class jm9 extends View implements evb {
    public final hvb a;
    public final Paint b;
    public kl0 c;

    public jm9(Context context, hvb hvbVar) {
        super(context);
        this.b = new Paint();
        this.a = hvbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.wl));
    }

    public kl0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, pl.M(6.0f), getMeasuredWidth(), pl.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(lvb.v0(lvb.wl, this.a));
    }
}
