package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class n79 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final e c;

    public n79(long j, e eVar) {
        this.b = j;
        this.c = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(q4b.e0(eVar.getMessagesController().N0(Long.valueOf(-j)), true));
                return;
            default:
                Bundle bundle = new Bundle();
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putBoolean("my_profile", true);
                bundle.putBoolean("open_gifts", true);
                eVar.presentFragment(new ProfileActivity(bundle, null));
                return;
        }
    }

    public n79(e eVar, long j) {
        this.c = eVar;
        this.b = j;
    }
}
