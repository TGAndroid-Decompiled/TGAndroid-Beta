package defpackage;

import android.graphics.Canvas;
public final class c9b extends l9b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(aje.v0(null, aje.X5, false));
        }
        super.onDraw(canvas);
    }
}
