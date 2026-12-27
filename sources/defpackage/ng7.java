package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class ng7 extends FrameLayout implements hrd {
    public TLRPC.User a;
    public pj6 b;
    public it4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        pj6 pj6Var = this.b;
        it4 it4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (it4Var.getVisibility() != 0) {
            z = false;
        }
        pj6Var.setVisibility(8);
        if (z) {
            it4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            it4Var.getLayoutParams().width = getMeasuredWidth();
            it4Var.setVisibility(0);
        }
        pj6Var.setVisibility(0);
        pj6Var.getLayoutParams().width = getMeasuredWidth() - an.M(24.0f);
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
            int v0 = ord.v0(null, ord.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                ord.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
