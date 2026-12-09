package defpackage;

import android.os.Bundle;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
public final class in0 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;

    public in0(int i, long j, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(kw1.fa(i, j));
                    return;
                }
                return;
            case 1:
                qfa.B(i).q0(ofa.b("/privacy", this.c, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            case 2:
                try {
                    SQLitePreparedStatement executeFast = ml7.a0(i).b.executeFast("REPLACE INTO search_recent VALUES(?, ?)");
                    executeFast.requery();
                    executeFast.bindLong(1, j);
                    executeFast.bindInteger(2, (int) (System.currentTimeMillis() / 1000));
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    if (j >= 0) {
                        S2.presentFragment(new PrivacyControlActivity(10, false));
                        return;
                    }
                    long j2 = -j;
                    if (we2.V(xi7.s1(i).M0(Long.valueOf(j2)))) {
                        S2.presentFragment(new jr8(j2));
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j2);
                    bundle.putInt("type", 3);
                    ai2 ai2Var = new ai2(bundle);
                    ai2Var.B0(xi7.s1(i).N0(j2));
                    S2.presentFragment(ai2Var);
                    return;
                }
                return;
        }
    }

    public in0(long j, int i, byte b) {
        this.a = b;
        this.c = j;
        this.b = i;
    }
}
