package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class o1a extends q1a {
    public final TLRPC.User b;

    public o1a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return rjc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == djc.h(djc.t0).e()) {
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
        zc0 zc0Var = new zc0((ewb) null);
        TLRPC.User user = this.b;
        zc0Var.q(user);
        imageReceiver.U(user, zc0Var, null);
    }
}
