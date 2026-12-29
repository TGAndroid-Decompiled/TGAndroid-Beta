package defpackage;

import android.view.View;
import org.telegram.tgnet.TLMethod;
public final class kr6 implements sg9, re {
    public final sr6 a;

    public kr6(sr6 sr6Var) {
        this.a = sr6Var;
    }

    @Override
    public final boolean f(int i, View view) {
        sr6 sr6Var = this.a;
        if ((i < sr6Var.H || i >= sr6Var.I) && (i < sr6Var.L || i >= sr6Var.M)) {
            return false;
        }
        ((rr6) view).y.callOnClick();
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
        sr6 sr6Var = this.a;
        tLMethod.peer = sr6Var.getMessagesController().n1(-sr6Var.n);
        long j = sr6Var.f;
        if (j == sr6Var.getUserConfig().e()) {
            tLMethod.admin_id = sr6Var.getMessagesController().u1(sr6Var.getUserConfig().f());
        } else {
            tLMethod.admin_id = sr6Var.getMessagesController().s1(j);
        }
        sr6Var.g0 = true;
        sr6Var.getConnectionsManager().sendRequest(tLMethod, new gr6(sr6Var, (byte) 0));
    }
}
