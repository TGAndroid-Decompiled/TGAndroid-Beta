package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dj6 implements ara {
    public final lj6 a;

    public dj6(lj6 lj6Var) {
        this.a = lj6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        lj6 lj6Var = this.a;
        ej6 ej6Var = lj6Var.R0;
        if (ej6Var == null) {
            Y = 0;
        } else {
            Y = ej6Var.Y(8);
        }
        lj6Var.S0.setText(fi6.G(Y, "LocationStories", new Object[0]));
        bj6 bj6Var = lj6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (bj6Var.a0 != z) {
            bj6Var.a0 = z;
            bj6Var.f();
            lj6Var.R.B0(0, bm.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final ag9 d() {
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
