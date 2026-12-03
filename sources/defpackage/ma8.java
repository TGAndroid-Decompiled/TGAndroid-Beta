package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ma8 extends zja {
    public final ob8 Q2;

    public ma8(ob8 ob8Var, Context context, String str, String str2, boolean z, ov0 ov0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, ov0Var);
        this.Q2 = ob8Var;
    }

    @Override
    public final void E() {
        super.E();
        this.Q2.T2 = null;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        ob8 ob8Var = this.Q2;
        c41 c41Var = new c41(ob8Var.W0, this.H0);
        if (bm6Var.m() == 1) {
            long j = bm6Var.j(0);
            if (j == ygc.h(this.a).n) {
                u31 G = c41Var.G(2131624187, 5000, pl.U2(qf6.a0(null, null, 2131744101, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat M0 = ah7.s1(i3).M0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = M0.title;
                    }
                    u31 G2 = c41Var.G(2131624029, 5000, pl.U2(qf6.a0(null, null, 2131744114, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    u31 G3 = c41Var.G(2131624029, 5000, pl.U2(qf6.a0(null, null, 2131744114, ah7.s1(i3).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            u31 Q = c41Var.Q(2131624029, 36, pl.U2(qf6.G(bm6Var.m(), "StorySharedToManyChats", Integer.valueOf(bm6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            ob8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void H0(View view) {
        this.Q2.d1();
    }
}
