package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class v extends jwa {
    public final a1 T2;

    public v(a1 a1Var, Context context, String str, String str2, z6c z6cVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = a1Var;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            b61 b61Var = new b61(frameLayout, this.K0);
            if (jv6Var.m() == 1) {
                long j = jv6Var.j(0);
                if (j == yuc.h(this.a).n) {
                    u51 G = b61Var.G(2131624202, 5000, cn.W2(uo6.a0(null, null, 2131754964, new Object[0])));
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
                        u51 G2 = b61Var.G(2131624029, 5000, cn.W2(uo6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        u51 G3 = b61Var.G(2131624029, 5000, cn.W2(uo6.a0(null, null, 2131754968, cq7.w1(i3).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                u51 Q = b61Var.Q(2131624029, 36, cn.W2(uo6.G(jv6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(jv6Var.m()))));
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
