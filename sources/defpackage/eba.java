package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class eba extends gba {
    public final TLRPC.User b;

    public eba(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return lvc.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == yuc.h(yuc.w0).e()) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putBoolean("my_profile", true);
            eVar.presentFragment(new ProfileActivity(bundle, null));
            return;
        }
        eVar.presentFragment(ProfileActivity.m3(user.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        le0 le0Var = new le0((z6c) null);
        TLRPC.User user = this.b;
        le0Var.q(user);
        imageReceiver.T(user, le0Var, null);
    }
}
