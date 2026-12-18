package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class e7a implements wd, i68 {
    public final r7a a;

    public e7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        u16 g = codVar.a.g(647);
        r7a r7aVar = this.a;
        r7aVar.U = g;
        r7aVar.f.requestLayout();
        return cod.b;
    }

    @Override
    public final void p(ee eeVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        v18.e().k(v18.w2, new Object[0]);
    }
}
