package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class mg6 implements hna {
    public final ug6 a;

    public mg6(ug6 ug6Var) {
        this.a = ug6Var;
    }

    @Override
    public final void W() {
        int W;
        boolean z;
        ug6 ug6Var = this.a;
        ng6 ng6Var = ug6Var.R0;
        if (ng6Var == null) {
            W = 0;
        } else {
            W = ng6Var.W(8);
        }
        ug6Var.S0.setText(of6.G(W, "LocationStories", new Object[0]));
        kg6 kg6Var = ug6Var.Q;
        if (W > 0) {
            z = true;
        } else {
            z = false;
        }
        if (kg6Var.a0 != z) {
            kg6Var.a0 = z;
            kg6Var.f();
            ug6Var.R.A0(0, ol.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final lc9 e() {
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
