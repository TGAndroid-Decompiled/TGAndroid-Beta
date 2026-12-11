package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class hi6 implements spa {
    public final pi6 a;

    public hi6(pi6 pi6Var) {
        this.a = pi6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        pi6 pi6Var = this.a;
        ii6 ii6Var = pi6Var.R0;
        if (ii6Var == null) {
            Y = 0;
        } else {
            Y = ii6Var.Y(8);
        }
        pi6Var.S0.setText(jh6.G(Y, "LocationStories", new Object[0]));
        fi6 fi6Var = pi6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (fi6Var.a0 != z) {
            fi6Var.a0 = z;
            fi6Var.f();
            pi6Var.R.A0(0, am.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final ye9 d() {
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
