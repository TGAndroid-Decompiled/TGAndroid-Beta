package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class s7a implements we, a78 {
    public final f8a a;

    public s7a(f8a f8aVar) {
        this.a = f8aVar;
    }

    @Override
    public final void y(ef efVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        v28.e().k(v28.w2, new Object[0]);
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 g = ipdVar.a.g(647);
        f8a f8aVar = this.a;
        f8aVar.U = g;
        f8aVar.f.requestLayout();
        return ipd.b;
    }
}
