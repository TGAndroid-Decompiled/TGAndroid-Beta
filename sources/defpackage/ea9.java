package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ea9 extends jwa {
    public final e T2;
    public final dya U2;

    public ea9(dya dyaVar, Context context, String str, String str2, z6c z6cVar, e eVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.U2 = dyaVar;
        this.T2 = eVar;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        b61 b0;
        String str;
        if (z && (b0 = b61.b0(this.T2)) != null) {
            if (jv6Var.m() == 1) {
                long j = jv6Var.j(0);
                if (j == yuc.h(this.a).n) {
                    u51 G = b0.G(2131624202, 5000, cn.W2(uo6.a0(null, null, 2131749668, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = O0.title;
                        }
                        u51 G2 = b0.G(2131624029, 5000, cn.W2(uo6.a0(null, null, 2131749672, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        u51 G3 = b0.G(2131624029, 5000, cn.W2(uo6.a0(null, null, 2131749672, cq7.w1(i3).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                u51 Q = b0.Q(2131624029, 36, cn.W2(uo6.G(jv6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(jv6Var.m()))));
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
