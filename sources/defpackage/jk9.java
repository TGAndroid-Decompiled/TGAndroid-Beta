package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class jk9 extends View implements ssb {
    public final vsb a;
    public final Paint b;
    public xk0 c;

    public jk9(Context context, vsb vsbVar) {
        super(context);
        this.b = new Paint();
        this.a = vsbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.wl));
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
        this.b.setColor(zsb.v0(zsb.wl, this.a));
    }
}
