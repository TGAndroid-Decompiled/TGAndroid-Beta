package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dk6 implements fra {
    public final lk6 a;

    public dk6(lk6 lk6Var) {
        this.a = lk6Var;
    }

    @Override
    public final void d0() {
        int Y;
        boolean z;
        lk6 lk6Var = this.a;
        ek6 ek6Var = lk6Var.U0;
        if (ek6Var == null) {
            Y = 0;
        } else {
            Y = ek6Var.Y(8);
        }
        lk6Var.V0.setText(fj6.G(Y, "LocationStories", new Object[0]));
        ck6 ck6Var = lk6Var.T;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (ck6Var.d0 != z) {
            ck6Var.d0 = z;
            ck6Var.f();
            lk6Var.U.C0(0, nm.M(200.0f), null);
        }
    }

    @Override
    public final bxb e() {
        return null;
    }

    @Override
    public final ch9 f() {
        return this.a.U;
    }

    @Override
    public final boolean f0() {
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
    public final void O() {
    }
}
