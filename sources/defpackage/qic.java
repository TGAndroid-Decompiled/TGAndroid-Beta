package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qic extends h66 {
    public final long t2;
    public final sic u2;

    public qic(sic sicVar, Context context, int i, jv6 jv6Var, long j, e eVar, long j2) {
        super(context, i, jv6Var, j, eVar, null);
        this.u2 = sicVar;
        this.t2 = j2;
    }

    @Override
    public final boolean I0() {
        TLRPC.Chat O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        if (O0 != null && fh2.y(3, O0)) {
            return true;
        }
        return false;
    }
}
