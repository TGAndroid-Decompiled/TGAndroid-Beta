package defpackage;

import android.graphics.Canvas;
public final class r6b extends r7b {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(wtb.w0(null, wtb.d6, false));
        }
        super.onDraw(canvas);
    }
}
