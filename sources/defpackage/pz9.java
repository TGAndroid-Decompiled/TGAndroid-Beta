package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class pz9 implements vd, vz7 {
    public final c0a a;

    public pz9(c0a c0aVar) {
        this.a = c0aVar;
    }

    @Override
    public final void o(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        rv7.e().k(rv7.w2, new Object[0]);
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        uw5 g = nddVar.a.g(647);
        c0a c0aVar = this.a;
        c0aVar.R = g;
        c0aVar.f.requestLayout();
        return ndd.b;
    }
}
