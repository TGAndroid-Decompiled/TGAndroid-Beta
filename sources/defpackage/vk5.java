package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class vk5 extends jwa {
    public final ul5 T2;

    public vk5(ul5 ul5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = ul5Var;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = jv6Var.m();
        ul5 ul5Var = this.T2;
        if (m == 1) {
            ul5Var.Y0().m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i), 41);
        } else {
            ul5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(jv6Var.m()), null, null);
        }
    }
}
