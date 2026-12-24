package defpackage;

import android.graphics.Canvas;
public final class ko5 extends qn {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(cn.M(-2.0f), cn.M(0.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
