package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s0b implements Runnable {
    public final byte a;
    public final sy0[] b;
    public final kyc c;
    public final long d;

    public s0b(sy0[] sy0VarArr, long j, kyc kycVar) {
        this.a = (byte) 3;
        this.b = sy0VarArr;
        this.d = j;
        this.c = kycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        kyc kycVar = this.c;
        sy0[] sy0VarArr = this.b;
        switch (b) {
            case 0:
                sy0VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if ((kycVar.flags & 8192) != 0) {
                        T.presentFragment(wu1.qa(kycVar.giveaway_post_id, j));
                        return;
                    } else {
                        T.presentFragment(wu1.ra(j));
                        return;
                    }
                }
                return;
            case 1:
                sy0VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    if ((kycVar.flags & 8192) != 0) {
                        T2.presentFragment(wu1.qa(kycVar.giveaway_post_id, j));
                        return;
                    } else {
                        T2.presentFragment(wu1.ra(j));
                        return;
                    }
                }
                return;
            case 2:
                sy0VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    if ((kycVar.flags & 8192) != 0) {
                        T3.presentFragment(wu1.qa(kycVar.giveaway_post_id, j));
                        return;
                    } else {
                        T3.presentFragment(wu1.ra(j));
                        return;
                    }
                }
                return;
            case 3:
                sy0VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", kycVar.msg_id);
                    T4.presentFragment(new wu1(bundle));
                    return;
                }
                return;
            default:
                sy0VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    if ((kycVar.flags & 8192) != 0) {
                        T5.presentFragment(wu1.qa(kycVar.giveaway_post_id, j));
                        return;
                    } else {
                        T5.presentFragment(wu1.ra(j));
                        return;
                    }
                }
                return;
        }
    }

    public s0b(sy0[] sy0VarArr, kyc kycVar, long j, byte b) {
        this.a = b;
        this.b = sy0VarArr;
        this.c = kycVar;
        this.d = j;
    }
}
