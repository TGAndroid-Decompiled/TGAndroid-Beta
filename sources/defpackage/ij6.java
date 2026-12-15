package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ij6 implements hra {
    public final qj6 a;

    public ij6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        qj6 qj6Var = this.a;
        jj6 jj6Var = qj6Var.R0;
        if (jj6Var == null) {
            Y = 0;
        } else {
            Y = jj6Var.Y(8);
        }
        qj6Var.S0.setText(ki6.G(Y, "LocationStories", new Object[0]));
        gj6 gj6Var = qj6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (gj6Var.a0 != z) {
            gj6Var.a0 = z;
            gj6Var.f();
            qj6Var.R.B0(0, bm.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final gg9 d() {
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
    public final void K() {
    }
}
