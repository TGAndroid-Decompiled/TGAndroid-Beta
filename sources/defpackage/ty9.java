package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ty9 extends vy9 {
    public final TLRPC.User b;

    public ty9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return ogc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == bgc.h(bgc.t0).e()) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putBoolean("my_profile", true);
            eVar.presentFragment(new ProfileActivity(bundle, null));
            return;
        }
        eVar.presentFragment(ProfileActivity.P2(user.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        bc0 bc0Var = new bc0((ysb) null);
        TLRPC.User user = this.b;
        bc0Var.q(user);
        imageReceiver.U(user, bc0Var, null);
    }
}
