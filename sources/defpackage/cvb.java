package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class cvb extends fja {
    public final evb Q2;

    public cvb(evb evbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = evbVar;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = fl6Var.m();
        pvb pvbVar = this.Q2.a;
        if (m == 1) {
            pvbVar.n0.m(((TLRPC.Dialog) fl6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            pvbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(fl6Var.m()), null, null);
        }
    }
}
