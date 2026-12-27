package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b2e extends FrameLayout implements hrd {
    public boolean a;
    public vg0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.W8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        vg0 vg0Var = this.b;
        if (vg0Var != null) {
            try {
                if (vg0Var.getImageReceiver() != null && (vg0Var.getImageReceiver().s() instanceof ix4)) {
                    ((ix4) vg0Var.getImageReceiver().s()).a(ord.v0(null, ord.W8, false));
                    vg0Var.invalidate();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
