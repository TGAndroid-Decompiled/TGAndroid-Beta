package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;
public final class bx extends HorizontalScrollView {
    public final zu5 a;
    public final dx b;

    public bx(dx dxVar, Activity activity, zu5 zu5Var) {
        super(activity);
        this.b = dxVar;
        this.a = zu5Var;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        dx dxVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        zu5 zu5Var = this.a;
        if (zu5Var.d != null) {
            zu5Var.d = null;
            zu5Var.f = null;
        }
        dx dxVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = dxVar2.f;
        if (pageblockpreformatted2 != null && pageblockpreformatted2.diff && !dxVar2.n) {
            bz bzVar = dxVar2.b;
            if (bzVar != null) {
                bzVar.L = i;
            }
            if (dxVar2.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) dxVar2.getParent();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt != dxVar2 && (childAt instanceof dx) && (pageblockpreformatted = (dxVar = (dx) childAt).f) != null && pageblockpreformatted.diff) {
                        dxVar.n = true;
                        dxVar.d.scrollTo(i, 0);
                        dxVar.n = false;
                    }
                }
            }
        }
    }
}
