package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d8b extends dia {
    public final p8b U2;

    public d8b(p8b p8bVar, Context context, String str, String str2, trb trbVar) {
        super(context, null, str, false, str2, false, trbVar);
        this.U2 = p8bVar;
    }

    @Override
    public final void H() {
        super.H();
        e eVar = this.U2.F1;
        if (eVar instanceof cv1) {
            hl.W2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((cv1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        hl.e3(new o69(this, ik6Var, i, (byte) 18), 100L);
    }
}
