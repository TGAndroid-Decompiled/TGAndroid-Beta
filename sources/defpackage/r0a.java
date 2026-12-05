package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class r0a extends t0a {
    public final TLRPC.User b;

    public r0a(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return bjc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == nic.h(nic.t0).e()) {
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
        pc0 pc0Var = new pc0((hvb) null);
        TLRPC.User user = this.b;
        pc0Var.q(user);
        imageReceiver.U(user, pc0Var, null);
    }
}
