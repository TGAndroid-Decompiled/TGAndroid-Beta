package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gy8 extends ija {
    public final e Q2;
    public final bla R2;

    public gy8(bla blaVar, Context context, String str, String str2, ysb ysbVar, e eVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.R2 = blaVar;
        this.Q2 = eVar;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        p31 b0;
        String str;
        if (z && (b0 = p31.b0(this.Q2)) != null) {
            if (gl6Var.m() == 1) {
                long j = gl6Var.j(0);
                if (j == bgc.h(this.a).n) {
                    h31 G = b0.G(2131624187, 5000, gl.T2(ve6.a0(null, null, 2131749740, new Object[0])));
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
                        h31 G2 = b0.G(2131624029, 5000, gl.T2(ve6.a0(null, null, 2131749744, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        h31 G3 = b0.G(2131624029, 5000, gl.T2(ve6.a0(null, null, 2131749744, fg7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                h31 Q = b0.Q(2131624029, 36, gl.T2(ve6.G(gl6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(gl6Var.m()))));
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
