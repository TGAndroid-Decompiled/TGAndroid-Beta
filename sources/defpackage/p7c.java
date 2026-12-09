package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p7c extends az5 {
    public final long q2;
    public final r7c r2;

    public p7c(r7c r7cVar, Context context, int i, wn6 wn6Var, long j, e eVar, long j2) {
        super(context, i, wn6Var, j, eVar, null);
        this.r2 = r7cVar;
        this.q2 = j2;
    }

    @Override
    public final boolean H0() {
        TLRPC.Chat M0 = this.r2.b.getMessagesController().M0(Long.valueOf(this.q2));
        if (M0 != null && we2.y(3, M0)) {
            return true;
        }
        return false;
    }
}
