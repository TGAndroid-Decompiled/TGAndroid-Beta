package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d2c extends gv5 {
    public final long u2;
    public final f2c v2;

    public d2c(f2c f2cVar, Context context, int i, zj6 zj6Var, long j, e eVar, long j2) {
        super(context, i, zj6Var, j, eVar, null);
        this.v2 = f2cVar;
        this.u2 = j2;
    }

    @Override
    public final boolean N0() {
        TLRPC.Chat N0 = this.v2.b.getMessagesController().N0(Long.valueOf(this.u2));
        if (N0 != null && de2.y(3, N0)) {
            return true;
        }
        return false;
    }
}
