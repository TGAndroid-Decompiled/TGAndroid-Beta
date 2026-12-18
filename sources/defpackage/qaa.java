package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class qaa extends saa {
    public final TLRPC.User b;

    public qaa(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return muc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == ztc.h(ztc.w0).e()) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putBoolean("my_profile", true);
            eVar.presentFragment(new ProfileActivity(bundle, null));
            return;
        }
        eVar.presentFragment(ProfileActivity.i3(user.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        ld0 ld0Var = new ld0((f6c) null);
        TLRPC.User user = this.b;
        ld0Var.q(user);
        imageReceiver.T(user, ld0Var, null);
    }
}
