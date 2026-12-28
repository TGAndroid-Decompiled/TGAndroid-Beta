package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hcb extends rma {
    public final tcb T2;

    public hcb(tcb tcbVar, Context context, String str, String str2, wie wieVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = tcbVar;
    }

    @Override
    public final void C() {
        super.C();
        e eVar = this.T2.E1;
        if (eVar instanceof yv1) {
            nm.a3(eVar.getParentActivity(), eVar.getClassGuid());
            if (((yv1) eVar).e0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        nm.i3(new wz8(this, xo6Var, i, (byte) 23), 100L);
    }
}
