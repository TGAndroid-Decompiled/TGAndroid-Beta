package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class kz9 extends mz9 {
    public final TLRPC.User b;

    public kz9(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return mhc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == ygc.h(ygc.t0).e()) {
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
        pc0 pc0Var = new pc0((stb) null);
        TLRPC.User user = this.b;
        pc0Var.q(user);
        imageReceiver.U(user, pc0Var, null);
    }
}
