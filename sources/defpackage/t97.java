package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class t97 extends FrameLayout implements zxb {
    public TLRPC.User a;
    public id6 b;
    public ro4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        id6 id6Var = this.b;
        ro4 ro4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (ro4Var.getVisibility() != 0) {
            z = false;
        }
        id6Var.setVisibility(8);
        if (z) {
            ro4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            ro4Var.getLayoutParams().width = getMeasuredWidth();
            ro4Var.setVisibility(0);
        }
        id6Var.setVisibility(0);
        id6Var.getLayoutParams().width = getMeasuredWidth() - bm.M(24.0f);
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
            int v0 = gyb.v0(null, gyb.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                gyb.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
