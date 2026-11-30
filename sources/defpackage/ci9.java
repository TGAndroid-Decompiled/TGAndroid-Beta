package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class ci9 extends View implements hqb {
    public final kqb a;
    public final Paint b;
    public mk0 c;

    public ci9(Context context, kqb kqbVar) {
        super(context);
        this.b = new Paint();
        this.a = kqbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.wl));
    }

    public mk0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, gl.M(6.0f), getMeasuredWidth(), gl.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(pqb.v0(pqb.wl, this.a));
    }
}
