package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class t0a implements re, t18 {
    public final d1a a;

    public t0a(d1a d1aVar) {
        this.a = d1aVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ex7.e().k(ex7.w2, new Object[0]);
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ex5 g = b4gVar.a.g(647);
        d1a d1aVar = this.a;
        d1aVar.U = g;
        d1aVar.f.requestLayout();
        return b4g.b;
    }
}
