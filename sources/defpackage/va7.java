package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class va7 extends FrameLayout implements h0c {
    public TLRPC.User a;
    public ud6 b;
    public po4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        ud6 ud6Var = this.b;
        po4 po4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (po4Var.getVisibility() != 0) {
            z = false;
        }
        ud6Var.setVisibility(8);
        if (z) {
            po4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            po4Var.getLayoutParams().width = getMeasuredWidth();
            po4Var.setVisibility(0);
        }
        ud6Var.setVisibility(0);
        ud6Var.getLayoutParams().width = getMeasuredWidth() - bm.M(24.0f);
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
            int v0 = p0c.v0(null, p0c.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                p0c.F1(getBackground(), v0, true);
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
