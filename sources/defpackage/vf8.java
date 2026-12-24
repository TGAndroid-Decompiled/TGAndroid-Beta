package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class vf8 extends tpa {
    public final vg8 Q2;

    public vf8(vg8 vg8Var, Context context, String str, String str2, boolean z, uv0 uv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, uv0Var);
        this.Q2 = vg8Var;
    }

    @Override
    public final void E() {
        super.E();
        this.Q2.A2 = null;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        vg8 vg8Var = this.Q2;
        j41 j41Var = new j41(vg8Var.D0, this.H0);
        if (kp6Var.m() == 1) {
            long j = kp6Var.j(0);
            if (j == znc.h(this.a).n) {
                b41 G = j41Var.G(2131624189, 5000, bm.W2(wi6.a0(null, null, 2131743941, new Object[0])));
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
                    b41 G2 = j41Var.G(2131624029, 5000, bm.W2(wi6.a0(null, null, 2131743954, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    b41 G3 = j41Var.G(2131624029, 5000, bm.W2(wi6.a0(null, null, 2131743954, pk7.u1(i3).Z1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            b41 Q = j41Var.Q(2131624029, 36, bm.W2(wi6.G(kp6Var.m(), "StorySharedToManyChats", Integer.valueOf(kp6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            vg8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void I0(View view) {
        this.Q2.V0();
    }
}
