package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class tw9 extends vw9 {
    public final TLRPC.User b;

    public tw9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return nec.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == aec.h(aec.t0).e()) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putBoolean("my_profile", true);
            eVar.presentFragment(new ProfileActivity(bundle, null));
            return;
        }
        eVar.presentFragment(ProfileActivity.S2(user.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        rc0 rc0Var = new rc0((wqb) null);
        TLRPC.User user = this.b;
        rc0Var.q(user);
        imageReceiver.U(user, rc0Var, null);
    }
}
