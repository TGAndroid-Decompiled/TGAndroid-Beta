package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class l1a implements vd, l18 {
    public final y1a a;

    public l1a(y1a y1aVar) {
        this.a = y1aVar;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 g = bhdVar.a.g(647);
        y1a y1aVar = this.a;
        y1aVar.R = g;
        y1aVar.f.requestLayout();
        return bhd.b;
    }

    @Override
    public final void u(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        xw7.e().k(xw7.w2, new Object[0]);
    }
}
