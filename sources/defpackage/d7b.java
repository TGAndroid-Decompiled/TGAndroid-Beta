package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d7b extends dha {
    public final p7b U2;

    public d7b(p7b p7bVar, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = p7bVar;
    }

    @Override
    public final void H() {
        super.H();
        e eVar = this.U2.F1;
        if (eVar instanceof zv1) {
            hm.V2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((zv1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        hm.d3(new p59(this, zj6Var, i, (byte) 18), 100L);
    }
}
