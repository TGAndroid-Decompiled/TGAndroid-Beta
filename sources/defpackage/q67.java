package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class q67 extends FrameLayout implements vsb {
    public TLRPC.User a;
    public t96 b;
    public sm4 c;
    public boolean d;
    public int e;

    @Override
    public final void onMeasure(int i, int i2) {
        t96 t96Var = this.b;
        sm4 sm4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824);
        boolean z = true;
        this.d = true;
        if (sm4Var.getVisibility() != 0) {
            z = false;
        }
        t96Var.setVisibility(8);
        if (z) {
            sm4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            sm4Var.getLayoutParams().width = getMeasuredWidth();
            sm4Var.setVisibility(0);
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
            int w0 = ctb.w0(null, ctb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                ctb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
