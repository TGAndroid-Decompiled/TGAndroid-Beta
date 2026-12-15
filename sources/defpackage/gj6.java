package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gj6 implements fra {
    public final oj6 a;

    public gj6(oj6 oj6Var) {
        this.a = oj6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        oj6 oj6Var = this.a;
        hj6 hj6Var = oj6Var.R0;
        if (hj6Var == null) {
            Y = 0;
        } else {
            Y = hj6Var.Y(8);
        }
        oj6Var.S0.setText(ii6.G(Y, "LocationStories", new Object[0]));
        ej6 ej6Var = oj6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (ej6Var.a0 != z) {
            ej6Var.a0 = z;
            ej6Var.f();
            oj6Var.R.B0(0, bm.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final eg9 d() {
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
