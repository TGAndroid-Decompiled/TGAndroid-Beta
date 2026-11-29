package defpackage;

import android.graphics.Canvas;
public final class t3b extends t4b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(brb.w0(null, brb.d6, false));
        }
        super.onDraw(canvas);
    }
}
