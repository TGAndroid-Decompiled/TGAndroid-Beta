package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.ui.PhotoViewer;
public final class ds8 extends nkb {
    private final Path w0;
    public boolean x0;
    public final hn y0;
    public final PhotoViewer z0;

    public ds8(PhotoViewer photoViewer) {
        super(photoViewer.r5, photoViewer.I, photoViewer.z2, photoViewer.f0);
        this.z0 = photoViewer;
        this.w0 = new Path();
        this.y0 = new hn(this, 0L, 420L, i83.h);
    }

    public final void m(boolean z, boolean z2) {
        this.x0 = z;
        if (!z2) {
            this.y0.f(z, true);
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.w0.rewind();
        Path.Direction direction = Path.Direction.CW;
        this.w0.addRoundRect(this.q0, cm.M(this.u0), cm.M(this.u0), direction);
        canvas.clipPath(this.w0);
        canvas.translate(-getX(), -getY());
        PhotoViewer photoViewer = this.z0;
        if (this == photoViewer.x5 || this == photoViewer.y5) {
            canvas.translate(-photoViewer.w5.getX(), -photoViewer.w5.getY());
        }
        photoViewer.P(canvas, this.p0, -13948117, 855638016, false, true, false);
        float d = this.y0.d(this.x0);
        if (d > 0.0f) {
            canvas.drawColor(j6c.p1(d, -1));
        }
        setTextColor(lq2.f(d, -1, -16777216));
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override
    public final void onDrawForeground(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.w0);
        super.onDrawForeground(canvas);
        canvas.restore();
    }
}
