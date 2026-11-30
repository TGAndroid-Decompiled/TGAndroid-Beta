package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uv8 extends xga {
    public final e U2;
    public final pia V2;

    public uv8(pia piaVar, Context context, String str, String str2, kqb kqbVar, e eVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.V2 = piaVar;
        this.U2 = eVar;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        e31 b0;
        String str;
        if (z && (b0 = e31.b0(this.U2)) != null) {
            if (ej6Var.m() == 1) {
                long j = ej6Var.j(0);
                if (j == pdc.h(this.a).n) {
                    w21 G = b0.G(2131624187, 5000, gl.T2(sc6.a0(null, null, 2131749740, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        w21 G2 = b0.G(2131624029, 5000, gl.T2(sc6.a0(null, null, 2131749744, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w21 G3 = b0.G(2131624029, 5000, gl.T2(sc6.a0(null, null, 2131749744, ce7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w21 Q = b0.Q(2131624029, 36, gl.T2(sc6.G(ej6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(ej6Var.m()))));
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
