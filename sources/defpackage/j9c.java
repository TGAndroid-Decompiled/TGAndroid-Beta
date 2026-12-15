package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j9c extends wz5 {
    public final long q2;
    public final l9c r2;

    public j9c(l9c l9cVar, Context context, int i, to6 to6Var, long j, e eVar, long j2) {
        super(context, i, to6Var, j, eVar, null);
        this.r2 = l9cVar;
        this.q2 = j2;
    }

    @Override
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        if (M0 != null && bf2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
