package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class e97 extends FrameLayout implements fwb {
    public TLRPC.User a;
    public ic6 b;
    public bo4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        ic6 ic6Var = this.b;
        bo4 bo4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (bo4Var.getVisibility() != 0) {
            z = false;
        }
        ic6Var.setVisibility(8);
        if (z) {
            bo4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            bo4Var.getLayoutParams().width = getMeasuredWidth();
            bo4Var.setVisibility(0);
        }
        ic6Var.setVisibility(0);
        ic6Var.getLayoutParams().width = getMeasuredWidth() - bm.M(24.0f);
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
            int x0 = nwb.x0(null, nwb.I5, false);
            if (x0 != this.e) {
                this.e = x0;
                nwb.H1(getBackground(), x0, true);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
