package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class u77 extends FrameLayout implements evb {
    public TLRPC.User a;
    public ya6 b;
    public vn4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        ya6 ya6Var = this.b;
        vn4 vn4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (vn4Var.getVisibility() != 0) {
            z = false;
        }
        ya6Var.setVisibility(8);
        if (z) {
            vn4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            vn4Var.getLayoutParams().width = getMeasuredWidth();
            vn4Var.setVisibility(0);
        }
        ya6Var.setVisibility(0);
        ya6Var.getLayoutParams().width = getMeasuredWidth() - pl.M(24.0f);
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
            int w0 = lvb.w0(null, lvb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                lvb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
