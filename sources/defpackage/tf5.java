package defpackage;

import android.graphics.Canvas;
public final class tf5 extends dn {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(pm.M(-2.0f), pm.M(0.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
