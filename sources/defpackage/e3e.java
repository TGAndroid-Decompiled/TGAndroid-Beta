package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e3e extends c66 {
    public final long t2;
    public final g3e u2;

    public e3e(g3e g3eVar, Context context, int i, fv6 fv6Var, long j, e eVar, long j2) {
        super(context, i, fv6Var, j, eVar, null);
        this.u2 = g3eVar;
        this.t2 = j2;
    }

    @Override
    public final boolean I0() {
        TLRPC.Chat O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        if (O0 != null && yg2.y(3, O0)) {
            return true;
        }
        return false;
    }
}
