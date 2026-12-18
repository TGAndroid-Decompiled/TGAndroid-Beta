package defpackage;

import android.graphics.Canvas;
public final class go3 extends qm {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(cm.M(-2.0f), cm.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
