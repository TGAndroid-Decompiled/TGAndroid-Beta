package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class aeb extends noa {
    public final meb T2;

    public aeb(meb mebVar, Context context, String str, String str2, ule uleVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = mebVar;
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
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        nm.i3(new n19(this, sp6Var, i, (byte) 21), 100L);
    }
}
