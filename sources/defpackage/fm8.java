package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fm8 extends bxa {
    public final fn8 T2;

    public fm8(fn8 fn8Var, Context context, String str, String str2, boolean z, gx0 gx0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, gx0Var);
        this.T2 = fn8Var;
    }

    @Override
    public final void C() {
        super.C();
        this.T2.D2 = null;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        fn8 fn8Var = this.T2;
        x51 x51Var = new x51(fn8Var.G0, this.K0);
        if (fv6Var.m() == 1) {
            long j = fv6Var.j(0);
            if (j == mfe.h(this.a).n) {
                q51 G = x51Var.G(2131624202, 5000, an.X2(qo6.a0(null, null, 2131743913, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = O0.title;
                    }
                    q51 G2 = x51Var.G(2131624029, 5000, an.X2(qo6.a0(null, null, 2131743926, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    q51 G3 = x51Var.G(2131624029, 5000, an.X2(qo6.a0(null, null, 2131743926, kq7.w1(i3).b2(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            q51 Q = x51Var.Q(2131624029, 36, an.X2(qo6.G(fv6Var.m(), "StorySharedToManyChats", Integer.valueOf(fv6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            fn8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void I0(View view) {
        this.T2.V0();
    }
}
