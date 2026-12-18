package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class jf7 extends FrameLayout implements c6c {
    public TLRPC.User a;
    public mi6 b;
    public js4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        mi6 mi6Var = this.b;
        js4 js4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (js4Var.getVisibility() != 0) {
            z = false;
        }
        mi6Var.setVisibility(8);
        if (z) {
            js4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            js4Var.getLayoutParams().width = getMeasuredWidth();
            js4Var.setVisibility(0);
        }
        mi6Var.setVisibility(0);
        mi6Var.getLayoutParams().width = getMeasuredWidth() - cm.M(24.0f);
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
            int v0 = j6c.v0(null, j6c.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                j6c.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
