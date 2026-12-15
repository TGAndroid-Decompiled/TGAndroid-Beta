package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ii4 implements vd, qf9 {
    public final byte a;
    public final kj4 b;

    public ii4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        kj4 kj4Var = this.b;
        bj4 bj4Var = (bj4) kj4Var.Q.get(i);
        if (bj4Var != null && (view instanceof tkc)) {
            tkc tkcVar = (tkc) view;
            kj4Var.C0(bj4Var, tkcVar.getName(), tkcVar.getCurrentObject(), bj4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                kj4Var.x0();
                return;
            case 1:
            default:
                kj4Var.finishFragment();
                return;
            case 2:
                de deVar2 = null;
                if (kj4Var.getParentActivity() != null) {
                    de deVar3 = new de(3, null, kj4Var.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = kj4Var.r.a;
                kj4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new lz3(kj4Var, deVar2, (byte) 2));
                return;
            case 3:
                kj4Var.x0();
                return;
        }
    }
}
