package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ki4 implements vd, tf9 {
    public final byte a;
    public final mj4 b;

    public ki4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        mj4 mj4Var = this.b;
        dj4 dj4Var = (dj4) mj4Var.Q.get(i);
        if (dj4Var != null && (view instanceof alc)) {
            alc alcVar = (alc) view;
            mj4Var.C0(dj4Var, alcVar.getName(), alcVar.getCurrentObject(), dj4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                mj4Var.x0();
                return;
            case 1:
            default:
                mj4Var.finishFragment();
                return;
            case 2:
                de deVar2 = null;
                if (mj4Var.getParentActivity() != null) {
                    de deVar3 = new de(3, null, mj4Var.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = mj4Var.r.a;
                mj4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new nz3(mj4Var, deVar2, (byte) 2));
                return;
            case 3:
                mj4Var.x0();
                return;
        }
    }
}
