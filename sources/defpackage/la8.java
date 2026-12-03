package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class la8 extends yja {
    public final nb8 Q2;

    public la8(nb8 nb8Var, Context context, String str, String str2, boolean z, nv0 nv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, nv0Var);
        this.Q2 = nb8Var;
    }

    @Override
    public final void E() {
        super.E();
        this.Q2.T2 = null;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        nb8 nb8Var = this.Q2;
        b41 b41Var = new b41(nb8Var.W0, this.H0);
        if (zl6Var.m() == 1) {
            long j = zl6Var.j(0);
            if (j == xgc.h(this.a).n) {
                t31 G = b41Var.G(2131624187, 5000, ol.T2(of6.a0(null, null, 2131744103, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = M0.title;
                    }
                    t31 G2 = b41Var.G(2131624029, 5000, ol.T2(of6.a0(null, null, 2131744116, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    t31 G3 = b41Var.G(2131624029, 5000, ol.T2(of6.a0(null, null, 2131744116, yg7.s1(i3).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            t31 Q = b41Var.Q(2131624029, 36, ol.T2(of6.G(zl6Var.m(), "StorySharedToManyChats", Integer.valueOf(zl6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            nb8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void H0(View view) {
        this.Q2.d1();
    }
}
