package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class jt9 implements fe, st7 {
    public final wt9 a;

    public jt9(wt9 wt9Var) {
        this.a = wt9Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        gs5 g = t5dVar.a.g(647);
        wt9 wt9Var = this.a;
        wt9Var.R = g;
        wt9Var.f.requestLayout();
        return t5d.b;
    }

    @Override
    public final void v(ie ieVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        op7.e().k(op7.u2, new Object[0]);
    }
}
