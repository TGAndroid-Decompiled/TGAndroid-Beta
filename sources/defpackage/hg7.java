package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class hg7 extends FrameLayout implements w6c {
    public TLRPC.User a;
    public tj6 b;
    public nt4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        tj6 tj6Var = this.b;
        nt4 nt4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (nt4Var.getVisibility() != 0) {
            z = false;
        }
        tj6Var.setVisibility(8);
        if (z) {
            nt4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            nt4Var.getLayoutParams().width = getMeasuredWidth();
            nt4Var.setVisibility(0);
        }
        tj6Var.setVisibility(0);
        tj6Var.getLayoutParams().width = getMeasuredWidth() - cn.M(24.0f);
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
            int v0 = d7c.v0(null, d7c.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                d7c.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
