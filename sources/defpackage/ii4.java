package defpackage;

import android.view.View;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
public final class ii4 implements vd, rh9 {
    public final byte a;
    public final kj4 b;

    public ii4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override
    public final boolean e(int i, View view) {
        kj4 kj4Var = this.b;
        cj4 cj4Var = (cj4) kj4Var.Q.get(i);
        if (cj4Var != null && (view instanceof wnc)) {
            wnc wncVar = (wnc) view;
            kj4Var.C0(cj4Var, wncVar.getName(), wncVar.getCurrentObject(), cj4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void u(de deVar, int i) {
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
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = kj4Var.r.a;
                kj4Var.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new oz3(kj4Var, deVar2, (byte) 3));
                return;
            case 3:
                kj4Var.x0();
                return;
        }
    }
}
