package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class i77 extends FrameLayout implements otb {
    public TLRPC.User a;
    public ma6 b;
    public kn4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        ma6 ma6Var = this.b;
        kn4 kn4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (kn4Var.getVisibility() != 0) {
            z = false;
        }
        ma6Var.setVisibility(8);
        if (z) {
            kn4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            kn4Var.getLayoutParams().width = getMeasuredWidth();
            kn4Var.setVisibility(0);
        }
        ma6Var.setVisibility(0);
        ma6Var.getLayoutParams().width = getMeasuredWidth() - ol.M(24.0f);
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
            int w0 = wtb.w0(null, wtb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                wtb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
