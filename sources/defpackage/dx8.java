package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dx8 extends dia {
    public final e U2;
    public final wja V2;

    public dx8(wja wjaVar, Context context, String str, String str2, trb trbVar, e eVar) {
        super(context, null, str, false, str2, false, trbVar);
        this.V2 = wjaVar;
        this.U2 = eVar;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        e31 b0;
        String str;
        if (z && (b0 = e31.b0(this.U2)) != null) {
            if (ik6Var.m() == 1) {
                long j = ik6Var.j(0);
                if (j == wec.h(this.a).n) {
                    w21 G = b0.G(2131624187, 5000, hl.T2(xd6.a0(null, null, 2131749740, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        w21 G2 = b0.G(2131624029, 5000, hl.T2(xd6.a0(null, null, 2131749744, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w21 G3 = b0.G(2131624029, 5000, hl.T2(xd6.a0(null, null, 2131749744, ef7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w21 Q = b0.Q(2131624029, 36, hl.T2(xd6.G(ik6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(ik6Var.m()))));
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
