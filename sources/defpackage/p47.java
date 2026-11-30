package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class p47 extends FrameLayout implements hqb {
    public TLRPC.User a;
    public s76 b;
    public pl4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        s76 s76Var = this.b;
        pl4 pl4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (pl4Var.getVisibility() != 0) {
            z = false;
        }
        s76Var.setVisibility(8);
        if (z) {
            pl4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            pl4Var.getLayoutParams().width = getMeasuredWidth();
            pl4Var.setVisibility(0);
        }
        s76Var.setVisibility(0);
        s76Var.getLayoutParams().width = getMeasuredWidth() - gl.M(24.0f);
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
            int w0 = pqb.w0(null, pqb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                pqb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
