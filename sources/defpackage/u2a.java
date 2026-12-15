package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class u2a extends w2a {
    public final TLRPC.User b;

    public u2a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return klc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == wkc.h(wkc.t0).e()) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putBoolean("my_profile", true);
            eVar.presentFragment(new ProfileActivity(bundle, null));
            return;
        }
        eVar.presentFragment(ProfileActivity.b3(user.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        ad0 ad0Var = new ad0((rxb) null);
        TLRPC.User user = this.b;
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
    }
}
