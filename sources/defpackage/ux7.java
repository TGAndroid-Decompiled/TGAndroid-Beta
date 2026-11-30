package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
public final class ux7 extends l99 implements ap7 {
    private Path f3;
    public yt2 g3;

    public ux7(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new a66());
        setAdapter(new r99());
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer Z0(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.F5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        yt2 yt2Var = this.g3;
        if (yt2Var != null) {
            yt2Var.accept(this.f3);
            canvas.save();
            canvas.clipPath(this.f3);
        }
        super.draw(canvas);
        if (this.g3 != null) {
            canvas.restore();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.F5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, km8.E(16.0f, gl.M(48.0f) * Math.min(sx7.a().size(), 6), 1073741824));
    }

    public void setMaskProvider(yt2 yt2Var) {
        this.g3 = yt2Var;
        invalidate();
    }
}
