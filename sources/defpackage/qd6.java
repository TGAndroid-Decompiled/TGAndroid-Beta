package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class qd6 implements hka {
    public final yd6 a;

    public qd6(yd6 yd6Var) {
        this.a = yd6Var;
    }

    @Override
    public final void U() {
        int W;
        boolean z;
        yd6 yd6Var = this.a;
        rd6 rd6Var = yd6Var.R0;
        if (rd6Var == null) {
            W = 0;
        } else {
            W = rd6Var.W(8);
        }
        yd6Var.S0.setText(sc6.G(W, "LocationStories", new Object[0]));
        od6 od6Var = yd6Var.Q;
        if (W > 0) {
            z = true;
        } else {
            z = false;
        }
        if (od6Var.a0 != z) {
            od6Var.a0 = z;
            od6Var.f();
            yd6Var.R.z0(0, gl.M(200.0f), null);
        }
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final l99 d() {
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
    public final boolean u() {
        return true;
    }

    @Override
    public final void H() {
    }
}
