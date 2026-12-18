package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class s8c extends tva {
    public final u8c T2;

    public s8c(u8c u8cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = u8cVar;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = cu6Var.m();
        f9c f9cVar = this.T2.a;
        if (m == 1) {
            f9cVar.q0.m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            f9cVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(cu6Var.m()), null, null);
        }
    }
}
