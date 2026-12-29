package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fc6 extends noa {
    public final jc6 T2;

    public fc6(jc6 jc6Var, Context context, String str, String str2, ule uleVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = jc6Var;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (sp6Var != null && sp6Var.m() == 1) {
            long j = ((g0c) sp6Var.n(0)).id;
            if (j != 0 && j != t9f.h(this.a).e()) {
                a0 = fj6.a0(null, null, 2131748826, mk7.w1(this.a).E1(j, true));
            } else {
                a0 = fj6.M0(2131748827, null);
            }
        } else {
            a0 = fj6.a0(null, null, 2131748829, fj6.G(i, "Chats", new Object[0]));
        }
        this.T2.f(nm.X2(a0));
    }
}
