package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class jl8 extends jwa {
    public final jm8 T2;

    public jl8(jm8 jm8Var, Context context, String str, String str2, boolean z, kx0 kx0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, kx0Var);
        this.T2 = jm8Var;
    }

    @Override
    public final void D() {
        super.D();
        this.T2.D2 = null;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        jm8 jm8Var = this.T2;
        b61 b61Var = new b61(jm8Var.G0, this.K0);
        if (jv6Var.m() == 1) {
            long j = jv6Var.j(0);
            if (j == yuc.h(this.a).n) {
                u51 G = b61Var.G(2131624202, 5000, cn.W2(uo6.a0(null, null, 2131743913, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = O0.title;
                    }
                    u51 G2 = b61Var.G(2131624029, 5000, cn.W2(uo6.a0(null, null, 2131743926, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    u51 G3 = b61Var.G(2131624029, 5000, cn.W2(uo6.a0(null, null, 2131743926, cq7.w1(i3).b2(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            u51 Q = b61Var.Q(2131624029, 36, cn.W2(uo6.G(jv6Var.m(), "StorySharedToManyChats", Integer.valueOf(jv6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            jm8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void I0(View view) {
        this.T2.V0();
    }
}
