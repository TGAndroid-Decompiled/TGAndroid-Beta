package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class bw9 implements md, lw7 {
    public final ow9 a;

    public bw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        es7.e().k(es7.u2, new Object[0]);
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        fu5 g = e9dVar.a.g(647);
        ow9 ow9Var = this.a;
        ow9Var.R = g;
        ow9Var.f.requestLayout();
        return e9d.b;
    }
}
