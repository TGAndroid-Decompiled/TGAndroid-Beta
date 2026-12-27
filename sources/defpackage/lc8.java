package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class lc8 extends oo9 implements a38 {
    private Path i3;
    public gy2 j3;

    public lc8(Context context) {
        super(context, null);
        this.i3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new xh6());
        setAdapter(new to9());
        setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer d1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.L5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        gy2 gy2Var = this.j3;
        if (gy2Var != null) {
            gy2Var.accept(this.i3);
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
        e38.e().b(this, e38.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.L5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(16.0f) + (an.M(48.0f) * Math.min(jc8.a().size(), 6)), 1073741824));
    }

    public void setMaskProvider(gy2 gy2Var) {
        this.j3 = gy2Var;
        invalidate();
    }
}
