package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class ux9 implements td, by7 {
    public final hy9 a;

    public ux9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override
    public final void r(wd wdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        yt7.e().k(yt7.w2, new Object[0]);
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        uu5 g = zadVar.a.g(647);
        hy9 hy9Var = this.a;
        hy9Var.R = g;
        hy9Var.f.requestLayout();
        return zad.b;
    }
}
