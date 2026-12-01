package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;
public final class dv extends HorizontalScrollView {
    public final xl5 a;
    public final fv b;

    public dv(fv fvVar, Activity activity, xl5 xl5Var) {
        super(activity);
        this.b = fvVar;
        this.a = xl5Var;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        fv fvVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        xl5 xl5Var = this.a;
        if (xl5Var.d != null) {
            xl5Var.d = null;
            xl5Var.f = null;
        }
        fv fvVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = fvVar2.f;
        if (pageblockpreformatted2 != null && pageblockpreformatted2.diff && !fvVar2.n) {
            cx cxVar = fvVar2.b;
            if (cxVar != null) {
                cxVar.I = i;
            }
            if (fvVar2.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) fvVar2.getParent();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt != fvVar2 && (childAt instanceof fv) && (pageblockpreformatted = (fvVar = (fv) childAt).f) != null && pageblockpreformatted.diff) {
                        fvVar.n = true;
                        fvVar.d.scrollTo(i, 0);
                        fvVar.n = false;
                    }
                }
            }
        }
    }
}
