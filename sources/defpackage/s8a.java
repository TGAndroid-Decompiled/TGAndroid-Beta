package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class s8a implements we, x78 {
    public final f9a a;

    public s8a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 g = rqdVar.a.g(647);
        f9a f9aVar = this.a;
        f9aVar.U = g;
        f9aVar.f.requestLayout();
        return rqd.b;
    }

    @Override
    public final void y(ef efVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        j38.e().k(j38.w2, new Object[0]);
    }
}
