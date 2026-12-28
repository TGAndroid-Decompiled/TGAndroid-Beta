package defpackage;

import android.os.Bundle;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
public final class bo0 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;

    public bo0(int i, long j, byte b) {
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
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yv1.qa(i, j));
                    return;
                }
                return;
            case 1:
                vfa.B(i).q0(tfa.c("/privacy", this.c, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            case 2:
                try {
                    SQLitePreparedStatement executeFast = xl7.b0(i).b.executeFast("REPLACE INTO search_recent VALUES(?, ?)");
                    executeFast.requery();
                    executeFast.bindLong(1, j);
                    executeFast.bindInteger(2, (int) (System.currentTimeMillis() / 1000));
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    if (j >= 0) {
                        T2.presentFragment(new PrivacyControlActivity(10, false));
                        return;
                    }
                    long j2 = -j;
                    if (pe2.V(gj7.w1(i).O0(Long.valueOf(j2)))) {
                        T2.presentFragment(new vr8(j2));
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j2);
                    bundle.putInt("type", 3);
                    uh2 uh2Var = new uh2(bundle);
                    uh2Var.J0(gj7.w1(i).P0(j2));
                    T2.presentFragment(uh2Var);
                    return;
                }
                return;
        }
    }

    public bo0(long j, int i, byte b) {
        this.a = b;
        this.c = j;
        this.b = i;
    }
}
