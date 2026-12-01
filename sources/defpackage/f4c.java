package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f4c extends nw5 {
    public final long q2;
    public final h4c r2;

    public f4c(h4c h4cVar, Context context, int i, gl6 gl6Var, long j, e eVar, long j2) {
        super(context, i, gl6Var, j, eVar, null);
        this.r2 = h4cVar;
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
