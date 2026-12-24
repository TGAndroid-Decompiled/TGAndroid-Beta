package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class db9 extends jxa {
    public final e T2;
    public final dza U2;

    public db9(dza dzaVar, Context context, String str, String str2, h8c h8cVar, e eVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.U2 = dzaVar;
        this.T2 = eVar;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        d61 b0;
        String str;
        if (z && (b0 = d61.b0(this.T2)) != null) {
            if (mv6Var.m() == 1) {
                long j = mv6Var.j(0);
                if (j == hwc.h(this.a).n) {
                    w51 G = b0.G(2131624202, 5000, cn.W2(xo6.a0(null, null, 2131749669, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat N0 = pq7.v1(i3).N0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = N0.title;
                        }
                        w51 G2 = b0.G(2131624029, 5000, cn.W2(xo6.a0(null, null, 2131749673, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w51 G3 = b0.G(2131624029, 5000, cn.W2(xo6.a0(null, null, 2131749673, pq7.v1(i3).a2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w51 Q = b0.Q(2131624029, 36, cn.W2(xo6.G(mv6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(mv6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                this.U2.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
