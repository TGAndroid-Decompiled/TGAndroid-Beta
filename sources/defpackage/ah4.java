package defpackage;

import android.view.View;
import org.telegram.tgnet.TLMethod;
public final class ah4 implements te, hb9 {
    public final byte a;
    public final yh4 b;

    public ah4(yh4 yh4Var, byte b) {
        this.a = b;
        this.b = yh4Var;
    }

    @Override
    public final boolean f(int i, View view) {
        yh4 yh4Var = this.b;
        th4 th4Var = (th4) yh4Var.T.get(i);
        if (th4Var != null && (view instanceof whf)) {
            whf whfVar = (whf) view;
            yh4Var.J0(th4Var, whfVar.getName(), whfVar.getCurrentObject(), th4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        yh4 yh4Var = this.b;
        switch (b) {
            case 0:
                yh4Var.D0();
                return;
            case 1:
            default:
                yh4Var.finishFragment();
                return;
            case 2:
                bf bfVar2 = null;
                if (yh4Var.getParentActivity() != null) {
                    bf bfVar3 = new bf(3, null, yh4Var.getParentActivity());
                    bfVar3.m0 = false;
                    bfVar3.show();
                    bfVar2 = bfVar3;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.id = yh4Var.r.a;
                yh4Var.getConnectionsManager().sendRequest(tLMethod, new sy3(yh4Var, bfVar2, (byte) 3));
                return;
            case 3:
                yh4Var.D0();
                return;
        }
    }
}
