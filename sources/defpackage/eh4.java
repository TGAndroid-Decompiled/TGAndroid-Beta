package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class eh4 implements md, cc9 {
    public final byte a;
    public final hi4 b;

    public eh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        hi4 hi4Var = this.b;
        xh4 xh4Var = (xh4) hi4Var.Q.get(i);
        if (xh4Var != null && (view instanceof vgc)) {
            vgc vgcVar = (vgc) view;
            hi4Var.B0(xh4Var, vgcVar.getName(), vgcVar.getCurrentObject(), xh4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                hi4Var.w0();
                return;
            case 1:
            default:
                hi4Var.finishFragment();
                return;
            case 2:
                pd pdVar2 = null;
                if (hi4Var.getParentActivity() != null) {
                    pd pdVar3 = new pd(3, null, hi4Var.getParentActivity());
                    pdVar3.j0 = false;
                    pdVar3.show();
                    pdVar2 = pdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = hi4Var.r.a;
                hi4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new py3(hi4Var, pdVar2, (byte) 2));
                return;
            case 3:
                hi4Var.w0();
                return;
        }
    }
}
