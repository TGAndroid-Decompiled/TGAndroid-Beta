package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g09 extends fla {
    public final e Q2;
    public final ana R2;

    public g09(ana anaVar, Context context, String str, String str2, hvb hvbVar, e eVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.R2 = anaVar;
        this.Q2 = eVar;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        c41 b0;
        String str;
        if (z && (b0 = c41.b0(this.Q2)) != null) {
            if (lm6Var.m() == 1) {
                long j = lm6Var.j(0);
                if (j == nic.h(this.a).n) {
                    u31 G = b0.G(2131624187, 5000, pl.U2(ag6.a0(null, null, 2131749740, new Object[0])));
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
                        u31 G2 = b0.G(2131624029, 5000, pl.U2(ag6.a0(null, null, 2131749744, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        u31 G3 = b0.G(2131624029, 5000, pl.U2(ag6.a0(null, null, 2131749744, kh7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                u31 Q = b0.Q(2131624029, 36, pl.U2(ag6.G(lm6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(lm6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                this.R2.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
