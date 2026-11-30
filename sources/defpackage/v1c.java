package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class v1c extends FrameLayout implements qrb {
    public boolean a;
    public de0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.c9));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(hl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        de0 de0Var = this.b;
        if (de0Var != null) {
            try {
                if (de0Var.getImageReceiver() != null && (de0Var.getImageReceiver().t() instanceof tp4)) {
                    ((tp4) de0Var.getImageReceiver().t()).a(xrb.w0(null, xrb.c9, false));
                    de0Var.invalidate();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
