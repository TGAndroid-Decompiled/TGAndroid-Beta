package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;
public final class vl8 extends huc {
    private final Path t0;
    public final en0 u0;
    public final PhotoViewer v0;

    public vl8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.v0 = photoViewer;
        this.t0 = new Path();
        this.u0 = new en0(photoViewer.c0, this, 0, false);
    }

    @Override
    public final void c(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        PhotoViewer photoViewer = this.v0;
        canvas.translate((-getX()) - photoViewer.Y7.getX(), (-getY()) - photoViewer.Y7.getY());
        photoViewer.Q(canvas, this.u0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (hqa.X && ((b = this.v0.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.v0.f0.invalidate();
        }
    }
}
