package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class be8 extends rma {
    public final bf8 T2;

    public be8(bf8 bf8Var, Context context, String str, String str2, boolean z, gw0 gw0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, gw0Var);
        this.T2 = bf8Var;
    }

    @Override
    public final void C() {
        super.C();
        this.T2.D2 = null;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        bf8 bf8Var = this.T2;
        u41 u41Var = new u41(bf8Var.G0, this.K0);
        if (xo6Var.m() == 1) {
            long j = xo6Var.j(0);
            if (j == b6f.h(this.a).n) {
                n41 G = u41Var.G(2131624202, 5000, nm.X2(ki6.a0(null, null, 2131743913, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    tub O0 = gj7.w1(i3).O0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = O0.title;
                    }
                    n41 G2 = u41Var.G(2131624029, 5000, nm.X2(ki6.a0(null, null, 2131743926, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    n41 G3 = u41Var.G(2131624029, 5000, nm.X2(ki6.a0(null, null, 2131743926, gj7.w1(i3).b2(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            n41 Q = u41Var.Q(2131624029, 36, nm.X2(ki6.G(xo6Var.m(), "StorySharedToManyChats", Integer.valueOf(xo6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            bf8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void I0(View view) {
        this.T2.V0();
    }
}
