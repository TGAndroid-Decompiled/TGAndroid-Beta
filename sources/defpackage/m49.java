package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class m49 extends tpa {
    public final e Q2;
    public final mra R2;

    public m49(mra mraVar, Context context, String str, String str2, k0c k0cVar, e eVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.R2 = mraVar;
        this.Q2 = eVar;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        j41 b0;
        String str;
        if (z && (b0 = j41.b0(this.Q2)) != null) {
            if (kp6Var.m() == 1) {
                long j = kp6Var.j(0);
                if (j == znc.h(this.a).n) {
                    b41 G = b0.G(2131624189, 5000, bm.W2(wi6.a0(null, null, 2131749702, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        b41 G2 = b0.G(2131624029, 5000, bm.W2(wi6.a0(null, null, 2131749706, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        b41 G3 = b0.G(2131624029, 5000, bm.W2(wi6.a0(null, null, 2131749706, pk7.u1(i3).Z1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                b41 Q = b0.Q(2131624029, 36, bm.W2(wi6.G(kp6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(kp6Var.m()))));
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
