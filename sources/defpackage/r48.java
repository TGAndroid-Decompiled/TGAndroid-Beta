package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class r48 extends kf9 implements uv7 {
    private Path i3;
    public ov2 j3;

    public r48(Context context) {
        super(context, null);
        this.i3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new tb6());
        setAdapter(new of9());
        setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer d1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.L5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ov2 ov2Var = this.j3;
        if (ov2Var != null) {
            ov2Var.accept(this.i3);
            canvas.save();
            canvas.clipPath(this.i3);
        }
        super.draw(canvas);
        if (this.j3 != null) {
            canvas.restore();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.L5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(16.0f) + (nm.M(48.0f) * Math.min(p48.a().size(), 6)), 1073741824));
    }

    public void setMaskProvider(ov2 ov2Var) {
        this.j3 = ov2Var;
        invalidate();
    }
}
