package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
public final class g08 extends ub9 implements kr7 {
    private Path f3;
    public su2 g3;

    public g08(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new a86());
        setAdapter(new cc9());
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer a1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.F5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        su2 su2Var = this.g3;
        if (su2Var != null) {
            su2Var.accept(this.f3);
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
        or7.e().b(this, or7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.e().n(this, or7.F5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, zo8.E(16.0f, gl.M(48.0f) * Math.min(e08.a().size(), 6), 1073741824));
    }

    public void setMaskProvider(su2 su2Var) {
        this.g3 = su2Var;
        invalidate();
    }
}
