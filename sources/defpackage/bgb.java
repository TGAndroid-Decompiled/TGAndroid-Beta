package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bgb extends tpa {
    public final ngb Q2;

    public bgb(ngb ngbVar, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = ngbVar;
    }

    @Override
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof zv1) {
            bm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((zv1) eVar).b0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.h3(new b29(this, kp6Var, i, (byte) 21), 100L);
    }
}
