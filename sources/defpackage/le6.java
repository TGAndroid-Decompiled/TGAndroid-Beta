package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class le6 implements oka {
    public final te6 a;

    public le6(te6 te6Var) {
        this.a = te6Var;
    }

    @Override
    public final void V() {
        int W;
        boolean z;
        te6 te6Var = this.a;
        me6 me6Var = te6Var.R0;
        if (me6Var == null) {
            W = 0;
        } else {
            W = me6Var.W(8);
        }
        te6Var.S0.setText(nd6.G(W, "LocationStories", new Object[0]));
        je6 je6Var = te6Var.Q;
        if (W > 0) {
            z = true;
        } else {
            z = false;
        }
        if (je6Var.a0 != z) {
            je6Var.a0 = z;
            je6Var.f();
            te6Var.R.y0(0, hm.L(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final u99 d() {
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
    public final void I() {
    }
}
