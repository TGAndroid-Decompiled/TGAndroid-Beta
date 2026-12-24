package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class uj6 implements ata {
    public final ck6 a;

    public uj6(ck6 ck6Var) {
        this.a = ck6Var;
    }

    @Override
    public final void V() {
        int X;
        boolean z;
        ck6 ck6Var = this.a;
        vj6 vj6Var = ck6Var.R0;
        if (vj6Var == null) {
            X = 0;
        } else {
            X = vj6Var.X(8);
        }
        ck6Var.S0.setText(wi6.G(X, "LocationStories", new Object[0]));
        sj6 sj6Var = ck6Var.Q;
        if (X > 0) {
            z = true;
        } else {
            z = false;
        }
        if (sj6Var.a0 != z) {
            sj6Var.a0 = z;
            sj6Var.f();
            ck6Var.R.C0(0, bm.M(200.0f), null);
        }
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final bi9 e() {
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
    public final boolean u() {
        return true;
    }

    @Override
    public final void J() {
    }
}
