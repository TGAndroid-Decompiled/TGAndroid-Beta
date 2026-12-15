package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class qz9 implements vd, wz7 {
    public final d0a a;

    public qz9(d0a d0aVar) {
        this.a = d0aVar;
    }

    @Override
    public final void o(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        sv7.e().k(sv7.w2, new Object[0]);
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        vw5 g = pddVar.a.g(647);
        d0a d0aVar = this.a;
        d0aVar.R = g;
        d0aVar.f.requestLayout();
        return pdd.b;
    }
}
