package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class uy9 extends wy9 {
    public final TLRPC.User b;

    public uy9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return rgc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == dgc.h(dgc.t0).e()) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putBoolean("my_profile", true);
            eVar.presentFragment(new ProfileActivity(bundle, null));
            return;
        }
        eVar.presentFragment(ProfileActivity.Q2(user.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        bc0 bc0Var = new bc0((atb) null);
        TLRPC.User user = this.b;
        bc0Var.q(user);
        imageReceiver.U(user, bc0Var, null);
    }
}
