package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ve6 implements nla {
    public final df6 a;

    public ve6(df6 df6Var) {
        this.a = df6Var;
    }

    @Override
    public final void U() {
        int W;
        boolean z;
        df6 df6Var = this.a;
        we6 we6Var = df6Var.R0;
        if (we6Var == null) {
            W = 0;
        } else {
            W = we6Var.W(8);
        }
        df6Var.S0.setText(xd6.G(W, "LocationStories", new Object[0]));
        te6 te6Var = df6Var.Q;
        if (W > 0) {
            z = true;
        } else {
            z = false;
        }
        if (te6Var.a0 != z) {
            te6Var.a0 = z;
            te6Var.f();
            df6Var.R.z0(0, hl.M(200.0f), null);
        }
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final ra9 d() {
        return this.a.R;
    }

    @Override
    public final TLRPC.Chat e() {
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
    public final void H() {
    }
}
