package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q09 extends qla {
    public final e Q2;
    public final mna R2;

    public q09(mna mnaVar, Context context, String str, String str2, nvb nvbVar, e eVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.R2 = mnaVar;
        this.Q2 = eVar;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        h41 b0;
        String str;
        if (z && (b0 = h41.b0(this.Q2)) != null) {
            if (qm6Var.m() == 1) {
                long j = qm6Var.j(0);
                if (j == uic.h(this.a).n) {
                    z31 G = b0.G(2131624188, 5000, ul.U2(fg6.a0(null, null, 2131749741, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        z31 G2 = b0.G(2131624029, 5000, ul.U2(fg6.a0(null, null, 2131749745, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        z31 G3 = b0.G(2131624029, 5000, ul.U2(fg6.a0(null, null, 2131749745, qh7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                z31 Q = b0.Q(2131624029, 36, ul.U2(fg6.G(qm6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(qm6Var.m()))));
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
