package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class no6 implements aza {
    public final vo6 a;

    public no6(vo6 vo6Var) {
        this.a = vo6Var;
    }

    @Override
    public final void c0() {
        int W;
        boolean z;
        vo6 vo6Var = this.a;
        oo6 oo6Var = vo6Var.U0;
        if (oo6Var == null) {
            W = 0;
        } else {
            W = oo6Var.W(8);
        }
        vo6Var.V0.setText(on6.G(W, "LocationStories", new Object[0]));
        lo6 lo6Var = vo6Var.T;
        if (W > 0) {
            z = true;
        } else {
            z = false;
        }
        if (lo6Var.d0 != z) {
            lo6Var.d0 = z;
            lo6Var.f();
            vo6Var.U.C0(0, cm.M(200.0f), null);
        }
    }

    @Override
    public final bn9 d() {
        return this.a.U;
    }

    @Override
    public final TLRPC.Chat e() {
        return null;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override
    public final boolean w() {
        return true;
    }

    @Override
    public final void N() {
    }
}
