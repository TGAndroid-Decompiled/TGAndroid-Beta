package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class v extends bxa {
    public final a1 T2;

    public v(a1 a1Var, Context context, String str, String str2, krd krdVar) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = a1Var;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            x51 x51Var = new x51(frameLayout, this.K0);
            if (fv6Var.m() == 1) {
                long j = fv6Var.j(0);
                if (j == mfe.h(this.a).n) {
                    q51 G = x51Var.G(2131624202, 5000, an.X2(qo6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = O0.title;
                        }
                        q51 G2 = x51Var.G(2131624029, 5000, an.X2(qo6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        q51 G3 = x51Var.G(2131624029, 5000, an.X2(qo6.a0(null, null, 2131754968, kq7.w1(i3).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                q51 Q = x51Var.Q(2131624029, 36, an.X2(qo6.G(fv6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(fv6Var.m()))));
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
