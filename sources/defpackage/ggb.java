package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ggb implements Runnable {
    public final byte a;
    public final h01[] b;
    public final TL_stars.StarsTransaction c;
    public final long d;

    public ggb(h01[] h01VarArr, long j, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 3;
        this.b = h01VarArr;
        this.d = j;
        this.c = starsTransaction;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        h01[] h01VarArr = this.b;
        switch (b) {
            case 0:
                h01VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T.presentFragment(wx1.na(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T.presentFragment(wx1.oa(j));
                        return;
                    }
                }
                return;
            case 1:
                h01VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T2.presentFragment(wx1.na(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T2.presentFragment(wx1.oa(j));
                        return;
                    }
                }
                return;
            case 2:
                h01VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T3.presentFragment(wx1.na(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T3.presentFragment(wx1.oa(j));
                        return;
                    }
                }
                return;
            case 3:
                h01VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", starsTransaction.msg_id);
                    T4.presentFragment(new wx1(bundle));
                    return;
                }
                return;
            default:
                h01VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    if ((starsTransaction.flags & 8192) != 0) {
                        T5.presentFragment(wx1.na(starsTransaction.giveaway_post_id, j));
                        return;
                    } else {
                        T5.presentFragment(wx1.oa(j));
                        return;
                    }
                }
                return;
        }
    }

    public ggb(h01[] h01VarArr, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = h01VarArr;
        this.c = starsTransaction;
        this.d = j;
    }
}
