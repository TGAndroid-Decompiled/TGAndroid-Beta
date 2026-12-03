package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class aab extends yja {
    public final mab Q2;

    public aab(mab mabVar, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = mabVar;
    }

    @Override
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof bw1) {
            ol.W2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((bw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        ol.e3(new p49(this, zl6Var, i, (byte) 19), 100L);
    }
}
