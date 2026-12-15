package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c9c extends uz5 {
    public final long q2;
    public final e9c r2;

    public c9c(e9c e9cVar, Context context, int i, ro6 ro6Var, long j, e eVar, long j2) {
        super(context, i, ro6Var, j, eVar, null);
        this.r2 = e9cVar;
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
