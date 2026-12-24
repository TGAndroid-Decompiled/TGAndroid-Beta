package defpackage;

import android.graphics.Canvas;
public final class cwc extends qn {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, cn.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
