package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;
public final class qv extends HorizontalScrollView {
    public final rm5 a;
    public final sv b;

    public qv(sv svVar, Activity activity, rm5 rm5Var) {
        super(activity);
        this.b = svVar;
        this.a = rm5Var;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        sv svVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        rm5 rm5Var = this.a;
        if (rm5Var.d != null) {
            rm5Var.d = null;
            rm5Var.f = null;
        }
        sv svVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = svVar2.f;
        if (pageblockpreformatted2 != null && pageblockpreformatted2.diff && !svVar2.n) {
            px pxVar = svVar2.b;
            if (pxVar != null) {
                pxVar.I = i;
            }
            if (svVar2.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) svVar2.getParent();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt != svVar2 && (childAt instanceof sv) && (pageblockpreformatted = (svVar = (sv) childAt).f) != null && pageblockpreformatted.diff) {
                        svVar.n = true;
                        svVar.d.scrollTo(i, 0);
                        svVar.n = false;
                    }
                }
            }
        }
    }
}
