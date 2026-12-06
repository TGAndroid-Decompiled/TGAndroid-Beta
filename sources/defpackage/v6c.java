package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v6c extends vx5 {
    public final long q2;
    public final x6c r2;

    public v6c(x6c x6cVar, Context context, int i, qm6 qm6Var, long j, e eVar, long j2) {
        super(context, i, qm6Var, j, eVar, null);
        this.r2 = x6cVar;
        this.q2 = j2;
    }

    @Override
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        if (M0 != null && se2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
