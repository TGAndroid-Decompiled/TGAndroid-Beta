package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;
public final class dw extends HorizontalScrollView {
    public final bu5 a;
    public final fw b;

    public dw(fw fwVar, Activity activity, bu5 bu5Var) {
        super(activity);
        this.b = fwVar;
        this.a = bu5Var;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        fw fwVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        bu5 bu5Var = this.a;
        if (bu5Var.d != null) {
            bu5Var.d = null;
            bu5Var.f = null;
        }
        fw fwVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = fwVar2.f;
        if (pageblockpreformatted2 != null && pageblockpreformatted2.diff && !fwVar2.n) {
            dy dyVar = fwVar2.b;
            if (dyVar != null) {
                dyVar.L = i;
            }
            if (fwVar2.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) fwVar2.getParent();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt != fwVar2 && (childAt instanceof fw) && (pageblockpreformatted = (fwVar = (fw) childAt).f) != null && pageblockpreformatted.diff) {
                        fwVar.n = true;
                        fwVar.d.scrollTo(i, 0);
                        fwVar.n = false;
                    }
                }
            }
        }
    }
}
