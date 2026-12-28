package defpackage;

import android.view.View;
import org.telegram.tgnet.TLMethod;
public final class pq6 implements af9, re {
    public final xq6 a;

    public pq6(xq6 xq6Var) {
        this.a = xq6Var;
    }

    @Override
    public final boolean f(int i, View view) {
        xq6 xq6Var = this.a;
        if ((i < xq6Var.H || i >= xq6Var.I) && (i < xq6Var.L || i >= xq6Var.M)) {
            return false;
        }
        ((wq6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        ?? tLMethod = new TLMethod();
        xq6 xq6Var = this.a;
        tLMethod.peer = xq6Var.getMessagesController().n1(-xq6Var.n);
        long j = xq6Var.f;
        if (j == xq6Var.getUserConfig().e()) {
            tLMethod.admin_id = xq6Var.getMessagesController().u1(xq6Var.getUserConfig().f());
        } else {
            tLMethod.admin_id = xq6Var.getMessagesController().s1(j);
        }
        xq6Var.g0 = true;
        xq6Var.getConnectionsManager().sendRequest(tLMethod, new lq6(xq6Var, (byte) 0));
    }
}
