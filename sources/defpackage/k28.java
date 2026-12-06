package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
public final class k28 extends ce9 implements ut7 {
    private Path g3;
    public pv2 h3;

    public k28(Context context) {
        super(context, null);
        this.g3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new l96());
        setAdapter(new ie9());
        setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer b1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.H5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        pv2 pv2Var = this.h3;
        if (pv2Var != null) {
            pv2Var.accept(this.g3);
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
        yt7.e().b(this, yt7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.H5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, er8.B(16.0f, ul.M(48.0f) * Math.min(i28.a().size(), 6), 1073741824));
    }

    public void setMaskProvider(pv2 pv2Var) {
        this.h3 = pv2Var;
        invalidate();
    }
}
