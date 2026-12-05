package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o6c extends qx5 {
    public final long q2;
    public final q6c r2;

    public o6c(q6c q6cVar, Context context, int i, lm6 lm6Var, long j, e eVar, long j2) {
        super(context, i, lm6Var, j, eVar, null);
        this.r2 = q6cVar;
        this.q2 = j2;
    }

    @Override
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        if (M0 != null && ne2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
