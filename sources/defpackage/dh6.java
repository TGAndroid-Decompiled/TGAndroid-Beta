package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dh6 implements dpa {
    public final lh6 a;

    public dh6(lh6 lh6Var) {
        this.a = lh6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        lh6 lh6Var = this.a;
        eh6 eh6Var = lh6Var.R0;
        if (eh6Var == null) {
            Y = 0;
        } else {
            Y = eh6Var.Y(8);
        }
        lh6Var.S0.setText(fg6.G(Y, "LocationStories", new Object[0]));
        bh6 bh6Var = lh6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (bh6Var.a0 != z) {
            bh6Var.a0 = z;
            bh6Var.f();
            lh6Var.R.A0(0, ul.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final ce9 d() {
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
    public final boolean v() {
        return true;
    }

    @Override
    public final void K() {
    }
}
