package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class hv9 implements ed, rv7 {
    public final uv9 a;

    public hv9(uv9 uv9Var) {
        this.a = uv9Var;
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        kt5 g = b8dVar.a.g(647);
        uv9 uv9Var = this.a;
        uv9Var.R = g;
        uv9Var.f.requestLayout();
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        kr7.e().k(kr7.u2, new Object[0]);
    }
}
