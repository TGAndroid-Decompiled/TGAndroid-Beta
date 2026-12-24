package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class fcb implements Runnable {
    public final byte a;
    public final meb b;

    public fcb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.a2();
                return;
            case 1:
                mebVar.onBackPressed();
                return;
            case 2:
                w51 Q = mebVar.U0().Q(2131624305, 24, xo6.M0(2131749638, null));
                ldb.a(Q);
                Q.j();
                return;
            case 3:
                Bundle bundle = new Bundle();
                long j = mebVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == hwc.h(mebVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                meb.h2(new ProfileActivity(bundle, null));
                return;
            default:
                new iq5(mebVar.getContext()).show();
                return;
        }
    }
}
