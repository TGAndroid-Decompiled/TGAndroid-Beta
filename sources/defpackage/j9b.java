package defpackage;

import android.graphics.Canvas;
public final class j9b extends s9b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(nwb.x0(null, nwb.d6, false));
        }
        super.onDraw(canvas);
    }
}
