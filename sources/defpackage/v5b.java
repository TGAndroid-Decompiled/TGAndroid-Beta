package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v5b implements Runnable {
    public final byte a;
    public final dz0[] b;
    public final TL_stars.StarsTransaction c;
    public final long d;

    public v5b(dz0[] dz0VarArr, long j, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 3;
        this.b = dz0VarArr;
        this.d = j;
        this.c = starsTransaction;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        dz0[] dz0VarArr = this.b;
        switch (b) {
            case 0:
                dz0VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T.presentFragment(yv1.qa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T.presentFragment(yv1.ra(j));
                        return;
                    }
                }
                return;
            case 1:
                dz0VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T2.presentFragment(yv1.qa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T2.presentFragment(yv1.ra(j));
                        return;
                    }
                }
                return;
            case 2:
                dz0VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T3.presentFragment(yv1.qa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T3.presentFragment(yv1.ra(j));
                        return;
                    }
                }
                return;
            case 3:
                dz0VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", starsTransaction.msg_id);
                    T4.presentFragment(new yv1(bundle));
                    return;
                }
                return;
            default:
                dz0VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T5.presentFragment(yv1.qa(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T5.presentFragment(yv1.ra(j));
                        return;
                    }
                }
                return;
        }
    }

    public v5b(dz0[] dz0VarArr, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = dz0VarArr;
        this.c = starsTransaction;
        this.d = j;
    }
}
