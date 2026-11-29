package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class cp2 extends FrameLayout implements tqb {
    public final df0 a;

    public cp2(Context context) {
        super(context);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var, dve.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = brb.R0;
        df0 df0Var = this.a;
        is3.a(canvas, drawable, (df0Var.getWidth() / 2.0f) + df0Var.getLeft(), (df0Var.getHeight() / 2.0f) + df0Var.getTop(), df0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(136.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
