package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class hbb implements Runnable {
    public final byte a;
    public final ndb b;

    public hbb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.a2();
                return;
            case 1:
                ndbVar.onBackPressed();
                return;
            case 2:
                u51 Q = ndbVar.U0().Q(2131624305, 24, uo6.M0(2131749637, null));
                mcb.a(Q);
                Q.j();
                return;
            case 3:
                Bundle bundle = new Bundle();
                long j = ndbVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == yuc.h(ndbVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                ndb.h2(new ProfileActivity(bundle, null));
                return;
            default:
                new eq5(ndbVar.getContext()).show();
                return;
        }
    }
}
