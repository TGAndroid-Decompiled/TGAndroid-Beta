package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ccc extends k06 {
    public final long q2;
    public final ecc r2;

    public ccc(ecc eccVar, Context context, int i, kp6 kp6Var, long j, e eVar, long j2) {
        super(context, i, kp6Var, j, eVar, null);
        this.r2 = eccVar;
        this.q2 = j2;
    }

    @Override
    public final boolean I0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        if (M0 != null && bf2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
