package defpackage;

import android.os.Bundle;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
public final class vn0 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;

    public vn0(int i, long j, byte b) {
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
                    T.presentFragment(wu1.qa(i, j));
                    return;
                }
                return;
            case 1:
                hba.B(i).q0(fba.d("/privacy", this.c, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
            case 2:
                try {
                    SQLitePreparedStatement executeFast = wi7.c0(i).b.executeFast("REPLACE INTO search_recent VALUES(?, ?)");
                    executeFast.requery();
                    executeFast.bindLong(1, j);
                    executeFast.bindInteger(2, (int) (System.currentTimeMillis() / 1000));
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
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
                    if (gd2.V(gg7.w1(i).O0(Long.valueOf(j2)))) {
                        T2.presentFragment(new qo8(j2));
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", j2);
                    bundle.putInt("type", 3);
                    ig2 ig2Var = new ig2(bundle);
                    ig2Var.J0(gg7.w1(i).P0(j2));
                    T2.presentFragment(ig2Var);
                    return;
                }
                return;
        }
    }

    public vn0(long j, int i, byte b) {
        this.a = b;
        this.c = j;
        this.b = i;
    }
}
