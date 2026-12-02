package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a5c extends hx5 {
    public final long q2;
    public final c5c r2;

    public a5c(c5c c5cVar, Context context, int i, am6 am6Var, long j, e eVar, long j2) {
        super(context, i, am6Var, j, eVar, null);
        this.r2 = c5cVar;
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
