package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class mr2 extends FrameLayout implements c6c {
    public final xf0 a;

    public mr2(Context context) {
        super(context);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(20.0f));
        addView(xf0Var, zdf.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = j6c.P0;
        xf0 xf0Var = this.a;
        rw3.a(canvas, drawable, (xf0Var.getWidth() / 2.0f) + xf0Var.getLeft(), (xf0Var.getHeight() / 2.0f) + xf0Var.getTop(), xf0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(136.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
