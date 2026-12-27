package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class hs2 extends FrameLayout implements hrd {
    public final vg0 a;

    public hs2(Context context) {
        super(context);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var, tzg.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = ord.P0;
        vg0 vg0Var = this.a;
        sx3.a(canvas, drawable, (vg0Var.getWidth() / 2.0f) + vg0Var.getLeft(), (vg0Var.getHeight() / 2.0f) + vg0Var.getTop(), vg0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(136.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
