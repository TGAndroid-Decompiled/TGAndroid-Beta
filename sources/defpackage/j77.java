package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class j77 extends FrameLayout implements ptb {
    public TLRPC.User a;
    public na6 b;
    public ln4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        na6 na6Var = this.b;
        ln4 ln4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (ln4Var.getVisibility() != 0) {
            z = false;
        }
        na6Var.setVisibility(8);
        if (z) {
            ln4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            ln4Var.getLayoutParams().width = getMeasuredWidth();
            ln4Var.setVisibility(0);
        }
        na6Var.setVisibility(0);
        na6Var.getLayoutParams().width = getMeasuredWidth() - ol.M(24.0f);
        this.d = false;
        super.onMeasure(i, makeMeasureSpec);
    }

    @Override
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = xtb.w0(null, xtb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                xtb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
