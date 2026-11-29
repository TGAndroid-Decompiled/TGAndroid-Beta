package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class li9 extends View implements tqb {
    public final wqb a;
    public final Paint b;
    public ml0 c;

    public li9(Context context, wqb wqbVar) {
        super(context);
        this.b = new Paint();
        this.a = wqbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.wl));
    }

    public ml0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, hm.L(6.0f), getMeasuredWidth(), hm.L(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(brb.v0(brb.wl, this.a));
    }
}
