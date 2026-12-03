package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bab extends zja {
    public final nab Q2;

    public bab(nab nabVar, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = nabVar;
    }

    @Override
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof cw1) {
            pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((cw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        pl.f3(new q49(this, bm6Var, i, (byte) 19), 100L);
    }
}
