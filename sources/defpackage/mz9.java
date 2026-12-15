package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class mz9 implements vd, sz7 {
    public final zz9 a;

    public mz9(zz9 zz9Var) {
        this.a = zz9Var;
    }

    @Override
    public final void o(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ov7.e().k(ov7.w2, new Object[0]);
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        sw5 g = eddVar.a.g(647);
        zz9 zz9Var = this.a;
        zz9Var.R = g;
        zz9Var.f.requestLayout();
        return edd.b;
    }
}
