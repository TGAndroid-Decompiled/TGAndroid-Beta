package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import org.telegram.ui.PhotoViewer;
public final class en8 extends peb {
    private final Path t0;
    public boolean u0;
    public final gn v0;
    public final PhotoViewer w0;

    public en8(PhotoViewer photoViewer) {
        super(photoViewer.o5, photoViewer.F, photoViewer.w2, photoViewer.c0);
        this.w0 = photoViewer;
        this.t0 = new Path();
        this.v0 = new gn(this, 0L, 420L, a73.h);
    }

    public final void m(boolean z, boolean z2) {
        this.u0 = z;
        if (!z2) {
            this.v0.g(z, true);
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.t0.rewind();
        Path.Direction direction = Path.Direction.CW;
        this.t0.addRoundRect(this.n0, bm.M(this.r0), bm.M(this.r0), direction);
        canvas.clipPath(this.t0);
        canvas.translate(-getX(), -getY());
        PhotoViewer photoViewer = this.w0;
        if (this == photoViewer.u5 || this == photoViewer.v5) {
            canvas.translate(-photoViewer.t5.getX(), -photoViewer.t5.getY());
        }
        photoViewer.Q(canvas, this.m0, -13948117, 855638016, false, true, false);
        float e = this.v0.e(this.u0);
        if (e > 0.0f) {
            canvas.drawColor(p0c.p1(e, -1));
        }
        setTextColor(fp2.f(e, -1, -16777216));
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override
    public final void onDrawForeground(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.t0);
        super.onDrawForeground(canvas);
        canvas.restore();
    }
}
