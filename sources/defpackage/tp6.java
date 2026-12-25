package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class tp6 implements qza {
    public final bq6 a;

    public tp6(bq6 bq6Var) {
        this.a = bq6Var;
    }

    @Override
    public final void c0() {
        int X;
        boolean z;
        bq6 bq6Var = this.a;
        up6 up6Var = bq6Var.U0;
        if (up6Var == null) {
            X = 0;
        } else {
            X = up6Var.X(8);
        }
        bq6Var.V0.setText(uo6.G(X, "LocationStories", new Object[0]));
        rp6 rp6Var = bq6Var.T;
        if (X > 0) {
            z = true;
        } else {
            z = false;
        }
        if (rp6Var.d0 != z) {
            rp6Var.d0 = z;
            rp6Var.f();
            bq6Var.U.C0(0, cn.M(200.0f), null);
        }
    }

    @Override
    public final un9 d() {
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
    public final boolean x() {
        return true;
    }

    @Override
    public final void N() {
    }
}
