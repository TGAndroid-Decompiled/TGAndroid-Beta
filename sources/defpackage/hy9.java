package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class hy9 implements ud, ty7 {
    public final uy9 a;

    public hy9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 g = kbdVar.a.g(647);
        uy9 uy9Var = this.a;
        uy9Var.R = g;
        uy9Var.f.requestLayout();
        return kbd.b;
    }

    @Override
    public final void p(ce ceVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ru7.e().k(ru7.w2, new Object[0]);
    }
}
