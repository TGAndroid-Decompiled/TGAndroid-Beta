package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public abstract class va7 extends FrameLayout implements rle {
    public k2d a;
    public od6 b;
    public lp4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        od6 od6Var = this.b;
        lp4 lp4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (lp4Var.getVisibility() != 0) {
            z = false;
        }
        od6Var.setVisibility(8);
        if (z) {
            lp4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            lp4Var.getLayoutParams().width = getMeasuredWidth();
            lp4Var.setVisibility(0);
        }
        od6Var.setVisibility(0);
        od6Var.getLayoutParams().width = getMeasuredWidth() - nm.M(24.0f);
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
            int v0 = yle.v0(null, yle.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                yle.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
