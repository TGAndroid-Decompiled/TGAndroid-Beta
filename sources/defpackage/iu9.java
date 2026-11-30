package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class iu9 implements fd, qu7 {
    public final vu9 a;

    public iu9(vu9 vu9Var) {
        this.a = vu9Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        os5 g = a7dVar.a.g(647);
        vu9 vu9Var = this.a;
        vu9Var.R = g;
        vu9Var.f.requestLayout();
        return a7d.b;
    }

    @Override
    public final void u(id idVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        lq7.e().k(lq7.u2, new Object[0]);
    }
}
