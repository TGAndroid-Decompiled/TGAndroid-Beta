package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sf6 implements qma {
    public final ag6 a;

    public sf6(ag6 ag6Var) {
        this.a = ag6Var;
    }

    @Override
    public final void V() {
        int W;
        boolean z;
        ag6 ag6Var = this.a;
        tf6 tf6Var = ag6Var.R0;
        if (tf6Var == null) {
            W = 0;
        } else {
            W = tf6Var.W(8);
        }
        ag6Var.S0.setText(ue6.G(W, "LocationStories", new Object[0]));
        qf6 qf6Var = ag6Var.Q;
        if (W > 0) {
            z = true;
        } else {
            z = false;
        }
        if (qf6Var.a0 != z) {
            qf6Var.a0 = z;
            qf6Var.f();
            ag6Var.R.A0(0, gl.M(200.0f), null);
        }
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final qb9 e() {
        return this.a.R;
    }

    @Override
    public final TLRPC.Chat f() {
        return null;
    }

    @Override
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void I() {
    }
}
