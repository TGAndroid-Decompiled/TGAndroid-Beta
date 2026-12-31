package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class fo2 extends FrameLayout implements tue {
    public final wf0 a;

    public fo2(Context context) {
        super(context);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(20.0f));
        addView(wf0Var, g2i.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = ave.P0;
        wf0 wf0Var = this.a;
        ct3.a(canvas, drawable, (wf0Var.getWidth() / 2.0f) + wf0Var.getLeft(), (wf0Var.getHeight() / 2.0f) + wf0Var.getTop(), wf0Var.getHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(136.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
