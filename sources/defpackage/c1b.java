package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class c1b extends rma {
    public final c3b T2;

    public c1b(c3b c3bVar, Context context, String str, String str2, wie wieVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, wieVar);
        this.T2 = c3bVar;
        this.U1 = true;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            u41 i2 = i();
            if (xo6Var.m() == 1) {
                long j = xo6Var.j(0);
                if (j == b6f.h(this.a).n) {
                    n41 G = i2.G(2131624202, 5000, nm.X2(ki6.a0(null, null, 2131748525, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i4 = this.a;
                    if (i3 < 0) {
                        tub O0 = gj7.w1(i4).O0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = O0.title;
                        }
                        n41 G2 = i2.G(2131624029, 5000, nm.X2(ki6.a0(null, null, 2131748529, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        n41 G3 = i2.G(2131624029, 5000, nm.X2(ki6.a0(null, null, 2131748529, gj7.w1(i4).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                n41 Q = i2.Q(2131624029, 36, nm.X2(ki6.G(xo6Var.m(), "LinkSharedToManyChats", Integer.valueOf(xo6Var.m()))));
                Q.s = false;
                Q.u = true;
                Q.j();
            }
            try {
                this.c.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void I0(View view) {
        qjb qjbVar;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            if (view instanceof uma) {
                qjbVar = sjb.b((uma) view);
            } else {
                qjbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            c3b c3bVar = this.T2;
            xa7 xa7Var = c3bVar.E2;
            if (xa7Var != null) {
                arrayList.add(xa7Var);
            } else if (c3bVar.q1() instanceof TL_stars.TL_starGiftUnique) {
                long e = b6f.h(c3bVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = gj7.w1(c3bVar.a).C1(e);
                tL_messageService.from_id = gj7.w1(c3bVar.a).C1(e);
                tL_messageService.date = ConnectionsManager.getInstance(c3bVar.a).getCurrentTime();
                ?? ibcVar = new ibc();
                ibcVar.gift = (TL_stars.TL_starGiftUnique) c3bVar.q1();
                ibcVar.upgrade = true;
                tL_messageService.action = ibcVar;
                xa7 xa7Var2 = new xa7(c3bVar.a, tL_messageService, false, false);
                xa7Var2.a6();
                arrayList.add(xa7Var2);
            } else {
                return;
            }
            xjb D = xjb.D(launchActivity, c3bVar.a);
            D.V = new bv1(c3bVar, D, view, (byte) 1);
            D.U(qjbVar, kgb.x(arrayList));
        }
    }
}
