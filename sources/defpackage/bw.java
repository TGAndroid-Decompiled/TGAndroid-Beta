package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;
public final class bw extends HorizontalScrollView {
    public final ep5 a;
    public final dw b;

    public bw(dw dwVar, Activity activity, ep5 ep5Var) {
        super(activity);
        this.b = dwVar;
        this.a = ep5Var;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        dw dwVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        ep5 ep5Var = this.a;
        if (ep5Var.d != null) {
            ep5Var.d = null;
            ep5Var.f = null;
        }
        dw dwVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = dwVar2.f;
        if (pageblockpreformatted2 != null && pageblockpreformatted2.diff && !dwVar2.n) {
            ay ayVar = dwVar2.b;
            if (ayVar != null) {
                ayVar.I = i;
            }
            if (dwVar2.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) dwVar2.getParent();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt != dwVar2 && (childAt instanceof dw) && (pageblockpreformatted = (dwVar = (dw) childAt).f) != null && pageblockpreformatted.diff) {
                        dwVar.n = true;
                        dwVar.d.scrollTo(i, 0);
                        dwVar.n = false;
                    }
                }
            }
        }
    }
}
