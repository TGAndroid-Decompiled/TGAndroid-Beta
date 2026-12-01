package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class v98 extends ija {
    public final xa8 Q2;

    public v98(xa8 xa8Var, Context context, String str, String str2, boolean z, bv0 bv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, bv0Var);
        this.Q2 = xa8Var;
    }

    @Override
    public final void F() {
        super.F();
        this.Q2.P2 = null;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        xa8 xa8Var = this.Q2;
        p31 p31Var = new p31(xa8Var.S0, this.H0);
        if (gl6Var.m() == 1) {
            long j = gl6Var.j(0);
            if (j == bgc.h(this.a).n) {
                h31 G = p31Var.G(2131624187, 5000, gl.T2(ve6.a0(null, null, 2131744109, new Object[0])));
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
                    h31 G2 = p31Var.G(2131624029, 5000, gl.T2(ve6.a0(null, null, 2131744122, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    h31 G3 = p31Var.G(2131624029, 5000, gl.T2(ve6.a0(null, null, 2131744122, fg7.s1(i3).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            h31 Q = p31Var.Q(2131624029, 36, gl.T2(ve6.G(gl6Var.m(), "StorySharedToManyChats", Integer.valueOf(gl6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            xa8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void H0(View view) {
        this.Q2.b1();
    }
}
