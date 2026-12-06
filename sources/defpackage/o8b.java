package defpackage;

import android.graphics.Canvas;
public final class o8b extends o9b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(svb.x0(null, svb.d6, false));
        }
        super.onDraw(canvas);
    }
}
