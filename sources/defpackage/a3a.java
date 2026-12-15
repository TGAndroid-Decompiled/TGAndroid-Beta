package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class a3a extends c3a {
    public final TLRPC.User b;

    public a3a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return wlc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == ilc.h(ilc.t0).e()) {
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
        ad0 ad0Var = new ad0((cyb) null);
        TLRPC.User user = this.b;
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
    }
}
