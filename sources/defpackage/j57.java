package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class j57 extends FrameLayout implements tqb {
    public TLRPC.User a;
    public n86 b;
    public xl4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        n86 n86Var = this.b;
        xl4 xl4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hm.L(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (xl4Var.getVisibility() != 0) {
            z = false;
        }
        n86Var.setVisibility(8);
        if (z) {
            xl4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            xl4Var.getLayoutParams().width = getMeasuredWidth();
            xl4Var.setVisibility(0);
        }
        n86Var.setVisibility(0);
        n86Var.getLayoutParams().width = getMeasuredWidth() - hm.L(24.0f);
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
            int w0 = brb.w0(null, brb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                brb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
