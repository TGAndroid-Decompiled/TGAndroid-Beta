package defpackage;

import android.graphics.Canvas;
public final class a6b extends el1 {
    @Override
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(etb.w0(null, etb.d6, false));
        }
        super.onDraw(canvas);
    }
}
