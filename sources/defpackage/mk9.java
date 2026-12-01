package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class mk9 extends View implements vsb {
    public final ysb a;
    public final Paint b;
    public xk0 c;

    public mk9(Context context, ysb ysbVar) {
        super(context);
        this.b = new Paint();
        this.a = ysbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.wl));
    }

    public xk0 getRow() {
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
        this.b.setColor(ctb.v0(ctb.wl, this.a));
    }
}
