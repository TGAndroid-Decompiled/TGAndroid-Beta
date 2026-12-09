package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class scb extends nma {
    public final fdb Q2;

    public scb(fdb fdbVar, Context context, String str, String str2, iwb iwbVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = fdbVar;
    }

    @Override
    public final void F() {
        super.F();
        e eVar = this.Q2.B1;
        if (eVar instanceof kw1) {
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((kw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new qz8(this, wn6Var, i, (byte) 21), 100L);
    }
}
