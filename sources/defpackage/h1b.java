package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class h1b implements Runnable {
    public final byte a;
    public final h3b b;

    public h1b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                long j = h3bVar.O1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == njc.h(h3bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                h3b.b2(new ProfileActivity(bundle, null));
                return;
            case 1:
                h3bVar.onBackPressed();
                return;
            default:
                new kj5(h3bVar.getContext()).show();
                return;
        }
    }
}
