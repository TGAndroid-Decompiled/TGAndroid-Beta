package defpackage;

import android.graphics.Canvas;
public final class e8b extends n8b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(lvb.w0(null, lvb.d6, false));
        }
        super.onDraw(canvas);
    }
}
