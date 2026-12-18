package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class v extends tva {
    public final a1 T2;

    public v(a1 a1Var, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = a1Var;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.T2.C2;
        if (z) {
            d51 d51Var = new d51(frameLayout, this.K0);
            if (cu6Var.m() == 1) {
                long j = cu6Var.j(0);
                if (j == ztc.h(this.a).n) {
                    w41 G = d51Var.G(2131624201, 5000, cm.V2(on6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        w41 G2 = d51Var.G(2131624029, 5000, cm.V2(on6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w41 G3 = d51Var.G(2131624029, 5000, cm.V2(on6.a0(null, null, 2131754968, ep7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w41 Q = d51Var.Q(2131624029, 36, cm.V2(on6.G(cu6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(cu6Var.m()))));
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
