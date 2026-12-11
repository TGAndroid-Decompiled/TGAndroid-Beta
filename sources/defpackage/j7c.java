package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j7c extends yy5 {
    public final long q2;
    public final l7c r2;

    public j7c(l7c l7cVar, Context context, int i, vn6 vn6Var, long j, e eVar, long j2) {
        super(context, i, vn6Var, j, eVar, null);
        this.r2 = l7cVar;
        this.q2 = j2;
    }

    @Override
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        if (M0 != null && ve2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
