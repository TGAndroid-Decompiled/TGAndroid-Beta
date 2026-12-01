package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i9b extends jja {
    public final u9b Q2;

    public i9b(u9b u9bVar, Context context, String str, String str2, atb atbVar) {
        super(context, null, str, false, str2, false, atbVar);
        this.Q2 = u9bVar;
    }

    @Override
    public final void F() {
        super.F();
        e eVar = this.Q2.B1;
        if (eVar instanceof ov1) {
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((ov1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new z39(this, fl6Var, i, (byte) 19), 100L);
    }
}
