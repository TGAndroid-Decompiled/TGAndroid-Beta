package defpackage;

import android.graphics.Canvas;
public final class qi5 extends bn {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(nm.M(-2.0f), nm.M(0.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
