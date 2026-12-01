package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h9b extends ija {
    public final t9b Q2;

    public h9b(t9b t9bVar, Context context, String str, String str2, ysb ysbVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = t9bVar;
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
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new q79(this, gl6Var, i, (byte) 18), 100L);
    }
}
