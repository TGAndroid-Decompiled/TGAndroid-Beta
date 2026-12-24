package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class v extends jxa {
    public final a1 T2;

    public v(a1 a1Var, Context context, String str, String str2, h8c h8cVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = a1Var;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            d61 d61Var = new d61(frameLayout, this.K0);
            if (mv6Var.m() == 1) {
                long j = mv6Var.j(0);
                if (j == hwc.h(this.a).n) {
                    w51 G = d61Var.G(2131624202, 5000, cn.W2(xo6.a0(null, null, 2131754964, new Object[0])));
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
                        w51 G2 = d61Var.G(2131624029, 5000, cn.W2(xo6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w51 G3 = d61Var.G(2131624029, 5000, cn.W2(xo6.a0(null, null, 2131754968, pq7.v1(i3).a2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w51 Q = d61Var.Q(2131624029, 36, cn.W2(xo6.G(mv6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(mv6Var.m()))));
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
