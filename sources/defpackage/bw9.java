package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class bw9 implements nd, lw7 {
    public final ow9 a;

    public bw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        es7.e().k(es7.u2, new Object[0]);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        gu5 g = d9dVar.a.g(647);
        ow9 ow9Var = this.a;
        ow9Var.R = g;
        ow9Var.f.requestLayout();
        return d9d.b;
    }
}
