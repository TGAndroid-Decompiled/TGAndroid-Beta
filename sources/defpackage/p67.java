package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class p67 extends FrameLayout implements xsb {
    public TLRPC.User a;
    public t96 b;
    public rm4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        t96 t96Var = this.b;
        rm4 rm4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (rm4Var.getVisibility() != 0) {
            z = false;
        }
        t96Var.setVisibility(8);
        if (z) {
            rm4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            rm4Var.getLayoutParams().width = getMeasuredWidth();
            rm4Var.setVisibility(0);
        }
        t96Var.setVisibility(0);
        t96Var.getLayoutParams().width = getMeasuredWidth() - gl.M(24.0f);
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
            int w0 = etb.w0(null, etb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                etb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
