package defpackage;

import android.graphics.Canvas;
public final class kh5 extends om {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(am.M(-2.0f), am.M(0.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
