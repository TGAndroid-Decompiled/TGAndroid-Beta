package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;
public final class ld8 extends djc {
    private final Path h0;
    public final xl0 i0;
    public final PhotoViewer j0;

    public ld8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.j0 = photoViewer;
        this.h0 = new Path();
        this.i0 = new xl0(photoViewer.c0, this, 0, false);
    }

    @Override
    public final void b(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        PhotoViewer photoViewer = this.j0;
        canvas.translate((-getX()) - photoViewer.W7.getX(), (-getY()) - photoViewer.W7.getY());
        photoViewer.P(canvas, this.i0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (kha.Z && ((b = this.j0.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.j0.f0.invalidate();
        }
    }
}
