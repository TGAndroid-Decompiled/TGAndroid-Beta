package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class lv9 implements ed, vv7 {
    public final yv9 a;

    public lv9(yv9 yv9Var) {
        this.a = yv9Var;
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        kt5 g = f8dVar.a.g(647);
        yv9 yv9Var = this.a;
        yv9Var.R = g;
        yv9Var.f.requestLayout();
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        or7.e().k(or7.u2, new Object[0]);
    }
}
