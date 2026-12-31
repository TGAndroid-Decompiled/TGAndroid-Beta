package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
public final class a28 extends rb9 implements ss7 {
    private Path i3;
    public au2 j3;

    public a28(Context context) {
        super(context, null);
        this.i3 = new Path();
        setWillNotDraw(false);
        setLayoutManager(new l86());
        setAdapter(new vb9());
        setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        setClipToPadding(false);
    }

    @Override
    public final Integer d1(int i) {
        return 285212671;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.L5) {
            getAdapter().f();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        au2 au2Var = this.j3;
        if (au2Var != null) {
            au2Var.accept(this.i3);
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
        ws7.e().b(this, ws7.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.L5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(16.0f) + (pm.M(48.0f) * Math.min(y18.a().size(), 6)), 1073741824));
    }

    public void setMaskProvider(au2 au2Var) {
        this.j3 = au2Var;
        invalidate();
    }
}
