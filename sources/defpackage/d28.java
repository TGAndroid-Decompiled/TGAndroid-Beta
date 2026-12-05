package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
public final class d28 extends td9 implements nt7 {
    private Path f3;
    public lv2 g3;

    public d28(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new g96());
        setAdapter(new yd9());
        setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer a1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.H5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        lv2 lv2Var = this.g3;
        if (lv2Var != null) {
            lv2Var.accept(this.f3);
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
        rt7.e().b(this, rt7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.H5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, xq8.E(16.0f, pl.M(48.0f) * Math.min(b28.a().size(), 6), 1073741824));
    }

    public void setMaskProvider(lv2 lv2Var) {
        this.g3 = lv2Var;
        invalidate();
    }
}
