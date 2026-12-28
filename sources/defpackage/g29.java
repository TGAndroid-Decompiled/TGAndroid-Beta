package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g29 extends rma {
    public final e T2;
    public final loa U2;

    public g29(loa loaVar, Context context, String str, String str2, wie wieVar, e eVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.U2 = loaVar;
        this.T2 = eVar;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        u41 b0;
        String str;
        if (z && (b0 = u41.b0(this.T2)) != null) {
            if (xo6Var.m() == 1) {
                long j = xo6Var.j(0);
                if (j == b6f.h(this.a).n) {
                    n41 G = b0.G(2131624202, 5000, nm.X2(ki6.a0(null, null, 2131749668, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        tub O0 = gj7.w1(i3).O0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = O0.title;
                        }
                        n41 G2 = b0.G(2131624029, 5000, nm.X2(ki6.a0(null, null, 2131749672, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        n41 G3 = b0.G(2131624029, 5000, nm.X2(ki6.a0(null, null, 2131749672, gj7.w1(i3).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                n41 Q = b0.Q(2131624029, 36, nm.X2(ki6.G(xo6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(xo6Var.m()))));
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
