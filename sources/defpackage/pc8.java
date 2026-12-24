package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class pc8 extends uo9 implements f38 {
    private Path i3;
    public oy2 j3;

    public pc8(Context context) {
        super(context, null);
        this.i3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new di6());
        setAdapter(new zo9());
        setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer d1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.L5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        oy2 oy2Var = this.j3;
        if (oy2Var != null) {
            oy2Var.accept(this.i3);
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
        j38.e().b(this, j38.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.L5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(16.0f) + (cn.M(48.0f) * Math.min(nc8.a().size(), 6)), 1073741824));
    }

    public void setMaskProvider(oy2 oy2Var) {
        this.j3 = oy2Var;
        invalidate();
    }
}
