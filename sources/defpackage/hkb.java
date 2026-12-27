package defpackage;

import android.graphics.Canvas;
public final class hkb extends qkb {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(ord.v0(null, ord.X5, false));
        }
        super.onDraw(canvas);
    }
}
