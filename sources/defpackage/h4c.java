package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h4c extends mw5 {
    public final long q2;
    public final j4c r2;

    public h4c(j4c j4cVar, Context context, int i, fl6 fl6Var, long j, e eVar, long j2) {
        super(context, i, fl6Var, j, eVar, null);
        this.r2 = j4cVar;
        this.q2 = j2;
    }

    @Override
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        if (M0 != null && ae2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
