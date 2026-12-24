package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class j4b implements Runnable {
    public final byte a;
    public final o6b b;

    public j4b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.a2();
                return;
            case 1:
                o6bVar.onBackPressed();
                return;
            case 2:
                b41 Q = o6bVar.U0().Q(2131624292, 24, wi6.M0(2131749671, null));
                n5b.a(Q);
                Q.j();
                return;
            case 3:
                Bundle bundle = new Bundle();
                long j = o6bVar.O1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == znc.h(o6bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                o6b.h2(new ProfileActivity(bundle, null));
                return;
            default:
                new uk5(o6bVar.getContext()).show();
                return;
        }
    }
}
