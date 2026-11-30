package defpackage;

import android.graphics.Canvas;
public final class t4b extends t5b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(xrb.w0(null, xrb.d6, false));
        }
        super.onDraw(canvas);
    }
}
