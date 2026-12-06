package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class c1a extends e1a {
    public final TLRPC.User b;

    public c1a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return ijc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == uic.h(uic.t0).e()) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putBoolean("my_profile", true);
            eVar.presentFragment(new ProfileActivity(bundle, null));
            return;
        }
        eVar.presentFragment(ProfileActivity.a3(user.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        uc0 uc0Var = new uc0((nvb) null);
        TLRPC.User user = this.b;
        uc0Var.q(user);
        imageReceiver.U(user, uc0Var, null);
    }
}
