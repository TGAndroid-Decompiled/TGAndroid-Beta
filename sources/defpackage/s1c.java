package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class s1c extends lu5 {
    public final long u2;
    public final u1c v2;

    public s1c(u1c u1cVar, Context context, int i, ej6 ej6Var, long j, e eVar, long j2) {
        super(context, i, ej6Var, j, eVar, null);
        this.v2 = u1cVar;
        this.u2 = j2;
    }

    @Override
    public final boolean N0() {
        TLRPC.Chat M0 = this.v2.b.getMessagesController().M0(Long.valueOf(this.u2));
        if (M0 != null && fd2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
