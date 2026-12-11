package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class fn9 extends View implements bwb {
    public final ewb a;
    public final Paint b;
    public wl0 c;

    public fn9(Context context, ewb ewbVar) {
        super(context);
        this.b = new Paint();
        this.a = ewbVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.ul));
    }

    public wl0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, am.M(6.0f), getMeasuredWidth(), am.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(jwb.w0(jwb.ul, this.a));
    }
}
