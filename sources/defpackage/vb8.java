package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class vb8 extends fla {
    public final wc8 Q2;

    public vb8(wc8 wc8Var, Context context, String str, String str2, boolean z, ov0 ov0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, ov0Var);
        this.Q2 = wc8Var;
    }

    @Override
    public final void E() {
        super.E();
        this.Q2.T2 = null;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        wc8 wc8Var = this.Q2;
        c41 c41Var = new c41(wc8Var.W0, this.H0);
        if (lm6Var.m() == 1) {
            long j = lm6Var.j(0);
            if (j == nic.h(this.a).n) {
                u31 G = c41Var.G(2131624187, 5000, pl.U2(ag6.a0(null, null, 2131744058, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = M0.title;
                    }
                    u31 G2 = c41Var.G(2131624029, 5000, pl.U2(ag6.a0(null, null, 2131744071, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    u31 G3 = c41Var.G(2131624029, 5000, pl.U2(ag6.a0(null, null, 2131744071, kh7.s1(i3).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            u31 Q = c41Var.Q(2131624029, 36, pl.U2(ag6.G(lm6Var.m(), "StorySharedToManyChats", Integer.valueOf(lm6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            wc8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void H0(View view) {
        this.Q2.d1();
    }
}
