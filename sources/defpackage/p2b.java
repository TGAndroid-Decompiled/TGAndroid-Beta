package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class p2b implements Runnable {
    public final byte a;
    public final v4b b;

    public p2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.a2();
                return;
            case 1:
                v4bVar.onBackPressed();
                return;
            case 2:
                o41 Q = v4bVar.U0().Q(2131624305, 24, fj6.M0(2131749637, null));
                u3b.a(Q);
                Q.j();
                return;
            case 3:
                Bundle bundle = new Bundle();
                long j = v4bVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == t9f.h(v4bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                v4b.h2(new ProfileActivity(bundle, null));
                return;
            default:
                new vp2(v4bVar.getContext()).show();
                return;
        }
    }
}
