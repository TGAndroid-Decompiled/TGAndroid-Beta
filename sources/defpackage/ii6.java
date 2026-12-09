package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ii6 implements ypa {
    public final qi6 a;

    public ii6(qi6 qi6Var) {
        this.a = qi6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        qi6 qi6Var = this.a;
        ji6 ji6Var = qi6Var.R0;
        if (ji6Var == null) {
            Y = 0;
        } else {
            Y = ji6Var.Y(8);
        }
        qi6Var.S0.setText(kh6.G(Y, "LocationStories", new Object[0]));
        gi6 gi6Var = qi6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (gi6Var.a0 != z) {
            gi6Var.a0 = z;
            gi6Var.f();
            qi6Var.R.A0(0, bm.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final hf9 d() {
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
