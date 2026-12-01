package defpackage;

import android.graphics.Canvas;
public final class u5b extends d6b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(zsb.w0(null, zsb.d6, false));
        }
        super.onDraw(canvas);
    }
}
