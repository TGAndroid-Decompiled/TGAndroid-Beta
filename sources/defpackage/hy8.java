package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hy8 extends jja {
    public final e Q2;
    public final cla R2;

    public hy8(cla claVar, Context context, String str, String str2, atb atbVar, e eVar) {
        super(context, null, str, false, str2, false, atbVar);
        this.R2 = claVar;
        this.Q2 = eVar;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        p31 b0;
        String str;
        if (z && (b0 = p31.b0(this.Q2)) != null) {
            if (fl6Var.m() == 1) {
                long j = fl6Var.j(0);
                if (j == dgc.h(this.a).n) {
                    h31 G = b0.G(2131624187, 5000, gl.T2(ue6.a0(null, null, 2131749740, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        h31 G2 = b0.G(2131624029, 5000, gl.T2(ue6.a0(null, null, 2131749744, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        h31 G3 = b0.G(2131624029, 5000, gl.T2(ue6.a0(null, null, 2131749744, fg7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                h31 Q = b0.Q(2131624029, 36, gl.T2(ue6.G(fl6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(fl6Var.m()))));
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
