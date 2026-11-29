package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class v78 extends dha {
    public final x88 U2;

    public v78(x88 x88Var, Context context, String str, String str2, boolean z, pv0 pv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, pv0Var);
        this.U2 = x88Var;
    }

    @Override
    public final void H() {
        super.H();
        this.U2.P2 = null;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        x88 x88Var = this.U2;
        d41 d41Var = new d41(x88Var.S0, this.J0);
        if (zj6Var.m() == 1) {
            long j = zj6Var.j(0);
            if (j == aec.h(this.a).n) {
                v31 G = d41Var.G(2131624185, 5000, hm.S2(nd6.a0(null, null, 2131744085, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = N0.title;
                    }
                    v31 G2 = d41Var.G(2131624029, 5000, hm.S2(nd6.a0(null, null, 2131744098, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    v31 G3 = d41Var.G(2131624029, 5000, hm.S2(nd6.a0(null, null, 2131744098, ye7.t1(i3).Y1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            v31 Q = d41Var.Q(2131624029, 36, hm.S2(nd6.G(zj6Var.m(), "StorySharedToManyChats", Integer.valueOf(zj6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            x88Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void N0(View view) {
        this.U2.b1();
    }
}
