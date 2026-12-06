package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sh4 implements td, sd9 {
    public final byte a;
    public final vi4 b;

    public sh4(vi4 vi4Var, byte b) {
        this.a = b;
        this.b = vi4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        vi4 vi4Var = this.b;
        mi4 mi4Var = (mi4) vi4Var.Q.get(i);
        if (mi4Var != null && (view instanceof ric)) {
            ric ricVar = (ric) view;
            vi4Var.B0(mi4Var, ricVar.getName(), ricVar.getCurrentObject(), mi4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        vi4 vi4Var = this.b;
        switch (b) {
            case 0:
                vi4Var.w0();
                return;
            case 1:
            default:
                vi4Var.finishFragment();
                return;
            case 2:
                wd wdVar2 = null;
                if (vi4Var.getParentActivity() != null) {
                    wd wdVar3 = new wd(3, null, vi4Var.getParentActivity());
                    wdVar3.j0 = false;
                    wdVar3.show();
                    wdVar2 = wdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = vi4Var.r.a;
                vi4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new vy3(vi4Var, wdVar2, (byte) 2));
                return;
            case 3:
                vi4Var.w0();
                return;
        }
    }
}
