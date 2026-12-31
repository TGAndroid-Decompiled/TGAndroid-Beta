package defpackage;

import android.view.View;
import org.telegram.tgnet.TLMethod;
public final class sn6 implements hb9, te {
    public final zn6 a;

    public sn6(zn6 zn6Var) {
        this.a = zn6Var;
    }

    @Override
    public final boolean f(int i, View view) {
        zn6 zn6Var = this.a;
        if ((i < zn6Var.H || i >= zn6Var.I) && (i < zn6Var.L || i >= zn6Var.M)) {
            return false;
        }
        ((yn6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        ?? tLMethod = new TLMethod();
        zn6 zn6Var = this.a;
        tLMethod.peer = zn6Var.getMessagesController().n1(-zn6Var.n);
        long j = zn6Var.f;
        if (j == zn6Var.getUserConfig().e()) {
            tLMethod.admin_id = zn6Var.getMessagesController().u1(zn6Var.getUserConfig().f());
        } else {
            tLMethod.admin_id = zn6Var.getMessagesController().s1(j);
        }
        zn6Var.g0 = true;
        zn6Var.getConnectionsManager().sendRequest(tLMethod, new pn6(zn6Var, (byte) 0));
    }
}
