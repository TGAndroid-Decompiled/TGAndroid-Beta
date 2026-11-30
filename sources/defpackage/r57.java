package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class r57 extends FrameLayout implements qrb {
    public TLRPC.User a;
    public v86 b;
    public ul4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        v86 v86Var = this.b;
        ul4 ul4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (ul4Var.getVisibility() != 0) {
            z = false;
        }
        v86Var.setVisibility(8);
        if (z) {
            ul4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            ul4Var.getLayoutParams().width = getMeasuredWidth();
            ul4Var.setVisibility(0);
        }
        v86Var.setVisibility(0);
        v86Var.getLayoutParams().width = getMeasuredWidth() - hl.M(24.0f);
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
            int w0 = xrb.w0(null, xrb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                xrb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
