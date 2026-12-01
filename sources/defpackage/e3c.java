package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class e3c extends FrameLayout implements xsb {
    public boolean a;
    public ne0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.c9));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, etb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        ne0 ne0Var = this.b;
        if (ne0Var != null) {
            try {
                if (ne0Var.getImageReceiver() != null && (ne0Var.getImageReceiver().t() instanceof pq4)) {
                    ((pq4) ne0Var.getImageReceiver().t()).a(etb.w0(null, etb.c9, false));
                    ne0Var.invalidate();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
