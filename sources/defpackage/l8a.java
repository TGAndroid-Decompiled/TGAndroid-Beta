package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class l8a implements ve, s78 {
    public final y8a a;

    public l8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 g = w9fVar.a.g(647);
        y8a y8aVar = this.a;
        y8aVar.U = g;
        y8aVar.f.requestLayout();
        return w9f.b;
    }

    @Override
    public final void o(df dfVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        e38.e().k(e38.w2, new Object[0]);
    }
}
