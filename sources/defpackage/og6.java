package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class og6 implements jna {
    public final wg6 a;

    public og6(wg6 wg6Var) {
        this.a = wg6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        wg6 wg6Var = this.a;
        pg6 pg6Var = wg6Var.R0;
        if (pg6Var == null) {
            Y = 0;
        } else {
            Y = pg6Var.Y(8);
        }
        wg6Var.S0.setText(qf6.G(Y, "LocationStories", new Object[0]));
        mg6 mg6Var = wg6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (mg6Var.a0 != z) {
            mg6Var.a0 = z;
            mg6Var.f();
            wg6Var.R.A0(0, pl.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final mc9 e() {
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
