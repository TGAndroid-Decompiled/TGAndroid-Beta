package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fpa extends rma {
    public final e T2;

    public fpa(Context context, String str, String str2, wie wieVar, e eVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = eVar;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        nm.i3(new wz8(this.T2, xo6Var, i, (byte) 13), 100L);
    }
}
