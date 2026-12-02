package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ng6 implements ina {
    public final vg6 a;

    public ng6(vg6 vg6Var) {
        this.a = vg6Var;
    }

    @Override
    public final void W() {
        int W;
        boolean z;
        vg6 vg6Var = this.a;
        og6 og6Var = vg6Var.R0;
        if (og6Var == null) {
            W = 0;
        } else {
            W = og6Var.W(8);
        }
        vg6Var.S0.setText(pf6.G(W, "LocationStories", new Object[0]));
        lg6 lg6Var = vg6Var.Q;
        if (W > 0) {
            z = true;
        } else {
            z = false;
        }
        if (lg6Var.a0 != z) {
            lg6Var.a0 = z;
            lg6Var.f();
            vg6Var.R.A0(0, ol.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final mc9 e() {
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
    public final void K() {
    }
}
