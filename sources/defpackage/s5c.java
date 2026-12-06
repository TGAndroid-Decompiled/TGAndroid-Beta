package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class s5c extends FrameLayout implements kvb {
    public boolean a;
    public gf0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.c9));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(ul.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        gf0 gf0Var = this.b;
        if (gf0Var != null) {
            try {
                if (gf0Var.getImageReceiver() != null && (gf0Var.getImageReceiver().t() instanceof ur4)) {
                    ((ur4) gf0Var.getImageReceiver().t()).a(svb.x0(null, svb.c9, false));
                    gf0Var.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
