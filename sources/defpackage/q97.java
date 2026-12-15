package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class q97 extends FrameLayout implements vxb {
    public TLRPC.User a;
    public fd6 b;
    public qo4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        fd6 fd6Var = this.b;
        qo4 qo4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (qo4Var.getVisibility() != 0) {
            z = false;
        }
        fd6Var.setVisibility(8);
        if (z) {
            qo4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            qo4Var.getLayoutParams().width = getMeasuredWidth();
            qo4Var.setVisibility(0);
        }
        fd6Var.setVisibility(0);
        fd6Var.getLayoutParams().width = getMeasuredWidth() - bm.M(24.0f);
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
            int v0 = cyb.v0(null, cyb.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                cyb.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
