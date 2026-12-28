package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class az9 implements re, c08 {
    public final kz9 a;

    public az9(kz9 kz9Var) {
        this.a = kz9Var;
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 g = g0gVar.a.g(647);
        kz9 kz9Var = this.a;
        kz9Var.U = g;
        kz9Var.f.requestLayout();
        return g0g.b;
    }

    @Override
    public final void u(ze zeVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        yv7.e().k(yv7.w2, new Object[0]);
    }
}
