package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class l0c extends una {
    public final n0c Q2;

    public l0c(n0c n0cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = n0cVar;
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = uo6Var.m();
        y0c y0cVar = this.Q2.a;
        if (m == 1) {
            y0cVar.n0.m(((TLRPC.Dialog) uo6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            y0cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(uo6Var.m()), null, null);
        }
    }
}
