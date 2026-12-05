package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class jx9 implements nd, ux7 {
    public final wx9 a;

    public jx9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        nu5 g = tadVar.a.g(647);
        wx9 wx9Var = this.a;
        wx9Var.R = g;
        wx9Var.f.requestLayout();
        return tad.b;
    }

    @Override
    public final void n(qd qdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        rt7.e().k(rt7.w2, new Object[0]);
    }
}
