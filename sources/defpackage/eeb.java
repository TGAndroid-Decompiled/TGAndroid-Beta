package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class eeb extends una {
    public final qeb Q2;

    public eeb(qeb qebVar, Context context, String str, String str2, ayb aybVar) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = qebVar;
    }

    @Override
    public final void F() {
        super.F();
        e eVar = this.Q2.B1;
        if (eVar instanceof gw1) {
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((gw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new jy8(this, uo6Var, i, (byte) 22), 100L);
    }
}
