package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dw8 extends dha {
    public final e U2;
    public final xia V2;

    public dw8(xia xiaVar, Context context, String str, String str2, wqb wqbVar, e eVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.V2 = xiaVar;
        this.U2 = eVar;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        d41 b0;
        String str;
        if (z && (b0 = d41.b0(this.U2)) != null) {
            if (zj6Var.m() == 1) {
                long j = zj6Var.j(0);
                if (j == aec.h(this.a).n) {
                    v31 G = b0.G(2131624185, 5000, hm.S2(nd6.a0(null, null, 2131749716, new Object[0])));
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
                        v31 G2 = b0.G(2131624029, 5000, hm.S2(nd6.a0(null, null, 2131749720, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        v31 G3 = b0.G(2131624029, 5000, hm.S2(nd6.a0(null, null, 2131749720, ye7.t1(i3).Y1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                v31 Q = b0.Q(2131624029, 36, hm.S2(nd6.G(zj6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(zj6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                this.V2.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
