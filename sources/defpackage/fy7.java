package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
public final class fy7 extends u99 implements kp7 {
    private Path f3;
    public uu2 g3;

    public fy7(Context context) {
        super(context, null);
        this.f3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new v66());
        setAdapter(new aa9());
        setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer Y0(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.F5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        uu2 uu2Var = this.g3;
        if (uu2Var != null) {
            uu2Var.accept(this.f3);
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
        op7.e().b(this, op7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.F5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, um8.E(16.0f, hm.L(48.0f) * Math.min(dy7.a().size(), 6), 1073741824));
    }

    public void setMaskProvider(uu2 uu2Var) {
        this.g3 = uu2Var;
        invalidate();
    }
}
