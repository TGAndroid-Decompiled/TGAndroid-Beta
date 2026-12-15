package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fj6 implements era {
    public final nj6 a;

    public fj6(nj6 nj6Var) {
        this.a = nj6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        nj6 nj6Var = this.a;
        gj6 gj6Var = nj6Var.R0;
        if (gj6Var == null) {
            Y = 0;
        } else {
            Y = gj6Var.Y(8);
        }
        nj6Var.S0.setText(hi6.G(Y, "LocationStories", new Object[0]));
        dj6 dj6Var = nj6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (dj6Var.a0 != z) {
            dj6Var.a0 = z;
            dj6Var.f();
            nj6Var.R.B0(0, bm.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final dg9 d() {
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
    public final void K() {
    }
}
