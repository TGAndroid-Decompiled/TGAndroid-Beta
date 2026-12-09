package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
public final class q38 extends hf9 implements zu7 {
    private Path g3;
    public vv2 h3;

    public q38(Context context) {
        super(context, null);
        this.g3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new ra6());
        setAdapter(new mf9());
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer b1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.H5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        vv2 vv2Var = this.h3;
        if (vv2Var != null) {
            vv2Var.accept(this.g3);
            canvas.save();
            canvas.clipPath(this.g3);
        }
        super.draw(canvas);
        if (this.h3 != null) {
            canvas.restore();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.H5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, js8.B(16.0f, bm.M(48.0f) * Math.min(o38.a().size(), 6), 1073741824));
    }

    public void setMaskProvider(vv2 vv2Var) {
        this.h3 = vv2Var;
        invalidate();
    }
}
