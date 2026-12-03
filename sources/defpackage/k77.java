package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class k77 extends FrameLayout implements ptb {
    public TLRPC.User a;
    public oa6 b;
    public mn4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        oa6 oa6Var = this.b;
        mn4 mn4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (mn4Var.getVisibility() != 0) {
            z = false;
        }
        oa6Var.setVisibility(8);
        if (z) {
            mn4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            mn4Var.getLayoutParams().width = getMeasuredWidth();
            mn4Var.setVisibility(0);
        }
        oa6Var.setVisibility(0);
        oa6Var.getLayoutParams().width = getMeasuredWidth() - pl.M(24.0f);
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
            int w0 = wtb.w0(null, wtb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                wtb.F1(getBackground(), w0, true);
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
