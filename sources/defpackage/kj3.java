package defpackage;

import android.graphics.Canvas;
public final class kj3 extends vl {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(hl.M(-2.0f), hl.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
