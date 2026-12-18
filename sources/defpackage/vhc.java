package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vhc extends c56 {
    public final long t2;
    public final xhc u2;

    public vhc(xhc xhcVar, Context context, int i, cu6 cu6Var, long j, e eVar, long j2) {
        super(context, i, cu6Var, j, eVar, null);
        this.u2 = xhcVar;
        this.t2 = j2;
    }

    @Override
    public final boolean H0() {
        TLRPC.Chat M0 = this.u2.b.getMessagesController().M0(Long.valueOf(this.t2));
        if (M0 != null && dg2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
