package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class k68 extends ch9 implements ax7 {
    private Path i3;
    public pv2 j3;

    public k68(Context context) {
        super(context, null);
        this.i3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new xb6());
        setAdapter(new gh9());
        setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer d1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.L5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        pv2 pv2Var = this.j3;
        if (pv2Var != null) {
            pv2Var.accept(this.i3);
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
        ex7.e().b(this, ex7.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.L5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(16.0f) + (nm.M(48.0f) * Math.min(i68.a().size(), 6)), 1073741824));
    }

    public void setMaskProvider(pv2 pv2Var) {
        this.j3 = pv2Var;
        invalidate();
    }
}
