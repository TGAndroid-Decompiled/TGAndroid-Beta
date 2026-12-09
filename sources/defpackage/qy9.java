package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class qy9 implements vd, gz7 {
    public final dz9 a;

    public qy9(dz9 dz9Var) {
        this.a = dz9Var;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        yv5 g = sbdVar.a.g(647);
        dz9 dz9Var = this.a;
        dz9Var.R = g;
        dz9Var.f.requestLayout();
        return sbd.b;
    }

    @Override
    public final void m(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        dv7.e().k(dv7.w2, new Object[0]);
    }
}
