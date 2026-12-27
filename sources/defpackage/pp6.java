package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pp6 implements i0b {
    public final xp6 a;

    public pp6(xp6 xp6Var) {
        this.a = xp6Var;
    }

    @Override
    public final void c0() {
        int X;
        boolean z;
        xp6 xp6Var = this.a;
        qp6 qp6Var = xp6Var.U0;
        if (qp6Var == null) {
            X = 0;
        } else {
            X = qp6Var.X(8);
        }
        xp6Var.V0.setText(qo6.G(X, "LocationStories", new Object[0]));
        np6 np6Var = xp6Var.T;
        if (X > 0) {
            z = true;
        } else {
            z = false;
        }
        if (np6Var.d0 != z) {
            np6Var.d0 = z;
            np6Var.f();
            xp6Var.U.C0(0, an.M(200.0f), null);
        }
    }

    @Override
    public final oo9 d() {
        return this.a.U;
    }

    @Override
    public final TLRPC.Chat e() {
        return null;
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
    public final boolean v() {
        return true;
    }

    @Override
    public final void M() {
    }
}
