package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class l5c extends FrameLayout implements evb {
    public boolean a;
    public bf0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.c9));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(pl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, lvb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        bf0 bf0Var = this.b;
        if (bf0Var != null) {
            try {
                if (bf0Var.getImageReceiver() != null && (bf0Var.getImageReceiver().t() instanceof sr4)) {
                    ((sr4) bf0Var.getImageReceiver().t()).a(lvb.w0(null, lvb.c9, false));
                    bf0Var.invalidate();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
