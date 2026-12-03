package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class aw9 implements md, kw7 {
    public final nw9 a;

    public aw9(nw9 nw9Var) {
        this.a = nw9Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ds7.e().k(ds7.u2, new Object[0]);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        eu5 g = d9dVar.a.g(647);
        nw9 nw9Var = this.a;
        nw9Var.R = g;
        nw9Var.f.requestLayout();
        return d9d.b;
    }
}
