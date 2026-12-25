package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;
public final class dx extends HorizontalScrollView {
    public final ev5 a;
    public final fx b;

    public dx(fx fxVar, Activity activity, ev5 ev5Var) {
        super(activity);
        this.b = fxVar;
        this.a = ev5Var;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        fx fxVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        ev5 ev5Var = this.a;
        if (ev5Var.d != null) {
            ev5Var.d = null;
            ev5Var.f = null;
        }
        fx fxVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = fxVar2.f;
        if (pageblockpreformatted2 != null && pageblockpreformatted2.diff && !fxVar2.n) {
            dz dzVar = fxVar2.b;
            if (dzVar != null) {
                dzVar.L = i;
            }
            if (fxVar2.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) fxVar2.getParent();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt != fxVar2 && (childAt instanceof fx) && (pageblockpreformatted = (fxVar = (fx) childAt).f) != null && pageblockpreformatted.diff) {
                        fxVar.n = true;
                        fxVar.d.scrollTo(i, 0);
                        fxVar.n = false;
                    }
                }
            }
        }
    }
}
