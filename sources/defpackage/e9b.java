package defpackage;

import android.graphics.Canvas;
public final class e9b extends n9b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(jwb.x0(null, jwb.d6, false));
        }
        super.onDraw(canvas);
    }
}
