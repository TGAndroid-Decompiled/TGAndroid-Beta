package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class oh4 implements nd, jd9 {
    public final byte a;
    public final ri4 b;

    public oh4(ri4 ri4Var, byte b) {
        this.a = b;
        this.b = ri4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        ri4 ri4Var = this.b;
        ii4 ii4Var = (ii4) ri4Var.Q.get(i);
        if (ii4Var != null && (view instanceof kic)) {
            kic kicVar = (kic) view;
            ri4Var.B0(ii4Var, kicVar.getName(), kicVar.getCurrentObject(), ii4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ri4 ri4Var = this.b;
        switch (b) {
            case 0:
                ri4Var.w0();
                return;
            case 1:
            default:
                ri4Var.finishFragment();
                return;
            case 2:
                qd qdVar2 = null;
                if (ri4Var.getParentActivity() != null) {
                    qd qdVar3 = new qd(3, null, ri4Var.getParentActivity());
                    qdVar3.j0 = false;
                    qdVar3.show();
                    qdVar2 = qdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ri4Var.r.a;
                ri4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new ry3(ri4Var, qdVar2, (byte) 2));
                return;
            case 3:
                ri4Var.w0();
                return;
        }
    }
}
