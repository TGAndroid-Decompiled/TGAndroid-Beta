package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p99 extends tva {
    public final e T2;
    public final mxa U2;

    public p99(mxa mxaVar, Context context, String str, String str2, f6c f6cVar, e eVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.U2 = mxaVar;
        this.T2 = eVar;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        d51 b0;
        String str;
        if (z && (b0 = d51.b0(this.T2)) != null) {
            if (cu6Var.m() == 1) {
                long j = cu6Var.j(0);
                if (j == ztc.h(this.a).n) {
                    w41 G = b0.G(2131624201, 5000, cm.V2(on6.a0(null, null, 2131749715, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        w41 G2 = b0.G(2131624029, 5000, cm.V2(on6.a0(null, null, 2131749719, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w41 G3 = b0.G(2131624029, 5000, cm.V2(on6.a0(null, null, 2131749719, ep7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w41 Q = b0.Q(2131624029, 36, cm.V2(on6.G(cu6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(cu6Var.m()))));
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
