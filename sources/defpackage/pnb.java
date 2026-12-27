package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pnb extends bxa {
    public final bob T2;

    public pnb(bob bobVar, Context context, String str, String str2, krd krdVar) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = bobVar;
    }

    @Override
    public final void C() {
        super.C();
        e eVar = this.T2.E1;
        if (eVar instanceof rx1) {
            an.a3(eVar.getParentActivity(), eVar.getClassGuid());
            if (((rx1) eVar).e0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        an.i3(new p89(this, fv6Var, i, (byte) 23), 100L);
    }
}
