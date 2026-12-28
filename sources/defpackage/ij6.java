package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ij6 implements mpa {
    public final qj6 a;

    public ij6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override
    public final void d0() {
        int Y;
        boolean z;
        qj6 qj6Var = this.a;
        jj6 jj6Var = qj6Var.U0;
        if (jj6Var == null) {
            Y = 0;
        } else {
            Y = jj6Var.Y(8);
        }
        qj6Var.V0.setText(ki6.G(Y, "LocationStories", new Object[0]));
        hj6 hj6Var = qj6Var.T;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (hj6Var.d0 != z) {
            hj6Var.d0 = z;
            hj6Var.f();
            qj6Var.U.C0(0, nm.M(200.0f), null);
        }
    }

    @Override
    public final tub e() {
        return null;
    }

    @Override
    public final kf9 f() {
        return this.a.U;
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override
    public final boolean x() {
        return true;
    }

    @Override
    public final void O() {
    }
}
