package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class tf6 implements tma {
    public final bg6 a;

    public tf6(bg6 bg6Var) {
        this.a = bg6Var;
    }

    @Override
    public final void V() {
        int W;
        boolean z;
        bg6 bg6Var = this.a;
        uf6 uf6Var = bg6Var.R0;
        if (uf6Var == null) {
            W = 0;
        } else {
            W = uf6Var.W(8);
        }
        bg6Var.S0.setText(ve6.G(W, "LocationStories", new Object[0]));
        rf6 rf6Var = bg6Var.Q;
        if (W > 0) {
            z = true;
        } else {
            z = false;
        }
        if (rf6Var.a0 != z) {
            rf6Var.a0 = z;
            rf6Var.f();
            bg6Var.R.A0(0, gl.M(200.0f), null);
        }
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final tb9 e() {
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
