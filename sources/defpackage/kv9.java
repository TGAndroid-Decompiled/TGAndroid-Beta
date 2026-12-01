package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class kv9 implements ed, uv7 {
    public final xv9 a;

    public kv9(xv9 xv9Var) {
        this.a = xv9Var;
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        lt5 g = e8dVar.a.g(647);
        xv9 xv9Var = this.a;
        xv9Var.R = g;
        xv9Var.f.requestLayout();
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        nr7.e().k(nr7.u2, new Object[0]);
    }
}
