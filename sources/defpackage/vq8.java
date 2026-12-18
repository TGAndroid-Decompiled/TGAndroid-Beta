package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;
public final class vq8 extends h1d {
    private final Path k0;
    public final xn0 l0;
    public final PhotoViewer m0;

    public vq8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.m0 = photoViewer;
        this.k0 = new Path();
        this.l0 = new xn0(photoViewer.f0, this, 0, false);
    }

    @Override
    public final void b(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        PhotoViewer photoViewer = this.m0;
        canvas.translate((-getX()) - photoViewer.b8.getX(), (-getY()) - photoViewer.b8.getY());
        photoViewer.P(canvas, this.l0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (hwa.Y && ((b = this.m0.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.m0.i0.invalidate();
        }
    }
}
