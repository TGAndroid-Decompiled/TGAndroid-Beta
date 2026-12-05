package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nbb extends fla {
    public final zbb Q2;

    public nbb(zbb zbbVar, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = zbbVar;
    }

    @Override
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof bw1) {
            pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((bw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        pl.f3(new a69(this, lm6Var, i, (byte) 19), 100L);
    }
}
