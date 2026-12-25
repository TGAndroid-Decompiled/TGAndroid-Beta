package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;
public final class jr8 extends g2d {
    private final Path w0;
    public final wo0 x0;
    public final PhotoViewer y0;

    public jr8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.y0 = photoViewer;
        this.w0 = new Path();
        this.x0 = new wo0(photoViewer.f0, this, 0, false);
    }

    @Override
    public final void c(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        PhotoViewer photoViewer = this.y0;
        canvas.translate((-getX()) - photoViewer.b8.getX(), (-getY()) - photoViewer.b8.getY());
        photoViewer.Q(canvas, this.x0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (xwa.X && ((b = this.y0.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.y0.i0.invalidate();
        }
    }
}
