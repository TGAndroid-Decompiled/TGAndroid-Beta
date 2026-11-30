package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class bt9 implements ed, it7 {
    public final ot9 a;

    public bt9(ot9 ot9Var) {
        this.a = ot9Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        lr5 g = i5dVar.a.g(647);
        ot9 ot9Var = this.a;
        ot9Var.R = g;
        ot9Var.f.requestLayout();
        return i5d.b;
    }

    @Override
    public final void w(hd hdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ep7.e().k(ep7.v2, new Object[0]);
    }
}
