package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;
public final class aw extends HorizontalScrollView {
    public final jo5 a;
    public final cw b;

    public aw(cw cwVar, Activity activity, jo5 jo5Var) {
        super(activity);
        this.b = cwVar;
        this.a = jo5Var;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        cw cwVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        jo5 jo5Var = this.a;
        if (jo5Var.d != null) {
            jo5Var.d = null;
            jo5Var.f = null;
        }
        cw cwVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = cwVar2.f;
        if (pageblockpreformatted2 != null && pageblockpreformatted2.diff && !cwVar2.n) {
            zx zxVar = cwVar2.b;
            if (zxVar != null) {
                zxVar.I = i;
            }
            if (cwVar2.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) cwVar2.getParent();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt != cwVar2 && (childAt instanceof cw) && (pageblockpreformatted = (cwVar = (cw) childAt).f) != null && pageblockpreformatted.diff) {
                        cwVar.n = true;
                        cwVar.d.scrollTo(i, 0);
                        cwVar.n = false;
                    }
                }
            }
        }
    }
}
