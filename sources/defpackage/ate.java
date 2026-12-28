package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ate extends FrameLayout implements tie {
    public boolean a;
    public cg0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.W8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(nm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        cg0 cg0Var = this.b;
        if (cg0Var != null) {
            try {
                if (cg0Var.getImageReceiver() != null && (cg0Var.getImageReceiver().s() instanceof jt4)) {
                    ((jt4) cg0Var.getImageReceiver().s()).a(aje.v0(null, aje.W8, false));
                    cg0Var.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
