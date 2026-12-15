package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u29 extends tna {
    public final e Q2;
    public final lpa R2;

    public u29(lpa lpaVar, Context context, String str, String str2, yxb yxbVar, e eVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.R2 = lpaVar;
        this.Q2 = eVar;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        m41 b0;
        String str;
        if (z && (b0 = m41.b0(this.Q2)) != null) {
            if (to6Var.m() == 1) {
                long j = to6Var.j(0);
                if (j == dlc.h(this.a).n) {
                    e41 G = b0.G(2131624188, 5000, bm.V2(hi6.a0(null, null, 2131749739, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = lj7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        e41 G2 = b0.G(2131624029, 5000, bm.V2(hi6.a0(null, null, 2131749743, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        e41 G3 = b0.G(2131624029, 5000, bm.V2(hi6.a0(null, null, 2131749743, lj7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                e41 Q = b0.Q(2131624029, 36, bm.V2(hi6.G(to6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(to6Var.m()))));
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
