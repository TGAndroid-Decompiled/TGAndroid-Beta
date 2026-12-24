package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class akc extends k66 {
    public final long t2;
    public final ckc u2;

    public akc(ckc ckcVar, Context context, int i, mv6 mv6Var, long j, e eVar, long j2) {
        super(context, i, mv6Var, j, eVar, null);
        this.u2 = ckcVar;
        this.t2 = j2;
    }

    @Override
    public final boolean I0() {
        TLRPC.Chat N0 = this.u2.b.getMessagesController().N0(Long.valueOf(this.t2));
        if (N0 != null && hh2.y(3, N0)) {
            return true;
        }
        return false;
    }
}
