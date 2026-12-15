package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class n97 extends FrameLayout implements oxb {
    public TLRPC.User a;
    public dd6 b;
    public oo4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        dd6 dd6Var = this.b;
        oo4 oo4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (oo4Var.getVisibility() != 0) {
            z = false;
        }
        dd6Var.setVisibility(8);
        if (z) {
            oo4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            oo4Var.getLayoutParams().width = getMeasuredWidth();
            oo4Var.setVisibility(0);
        }
        dd6Var.setVisibility(0);
        dd6Var.getLayoutParams().width = getMeasuredWidth() - bm.M(24.0f);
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
            int v0 = vxb.v0(null, vxb.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                vxb.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
