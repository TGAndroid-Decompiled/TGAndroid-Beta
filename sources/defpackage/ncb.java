package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ncb extends gma {
    public final adb Q2;

    public ncb(adb adbVar, Context context, String str, String str2, ewb ewbVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = adbVar;
    }

    @Override
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof hw1) {
            am.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((hw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        am.g3(new hz8(this, vn6Var, i, (byte) 21), 100L);
    }
}
