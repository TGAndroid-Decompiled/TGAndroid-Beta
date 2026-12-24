package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class jm8 extends jxa {
    public final jn8 T2;

    public jm8(jn8 jn8Var, Context context, String str, String str2, boolean z, lx0 lx0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, lx0Var);
        this.T2 = jn8Var;
    }

    @Override
    public final void D() {
        super.D();
        this.T2.D2 = null;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        jn8 jn8Var = this.T2;
        d61 d61Var = new d61(jn8Var.G0, this.K0);
        if (mv6Var.m() == 1) {
            long j = mv6Var.j(0);
            if (j == hwc.h(this.a).n) {
                w51 G = d61Var.G(2131624202, 5000, cn.W2(xo6.a0(null, null, 2131743910, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat N0 = pq7.v1(i3).N0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = N0.title;
                    }
                    w51 G2 = d61Var.G(2131624029, 5000, cn.W2(xo6.a0(null, null, 2131743923, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    w51 G3 = d61Var.G(2131624029, 5000, cn.W2(xo6.a0(null, null, 2131743923, pq7.v1(i3).a2(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            w51 Q = d61Var.Q(2131624029, 36, cn.W2(xo6.G(mv6Var.m(), "StorySharedToManyChats", Integer.valueOf(mv6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            jn8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void I0(View view) {
        this.T2.V0();
    }
}
