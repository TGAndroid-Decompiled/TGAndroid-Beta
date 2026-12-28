package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class v extends rma {
    public final a1 T2;

    public v(a1 a1Var, Context context, String str, String str2, wie wieVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = a1Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            u41 u41Var = new u41(frameLayout, this.K0);
            if (xo6Var.m() == 1) {
                long j = xo6Var.j(0);
                if (j == b6f.h(this.a).n) {
                    n41 G = u41Var.G(2131624202, 5000, nm.X2(ki6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        tub O0 = gj7.w1(i3).O0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = O0.title;
                        }
                        n41 G2 = u41Var.G(2131624029, 5000, nm.X2(ki6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        n41 G3 = u41Var.G(2131624029, 5000, nm.X2(ki6.a0(null, null, 2131754968, gj7.w1(i3).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                n41 Q = u41Var.Q(2131624029, 36, nm.X2(ki6.G(xo6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(xo6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                frameLayout.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
