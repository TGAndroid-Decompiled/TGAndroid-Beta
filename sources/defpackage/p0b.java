package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class p0b extends qla {
    public final m2b Q2;

    public p0b(m2b m2bVar, Context context, String str, String str2, nvb nvbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, nvbVar);
        this.Q2 = m2bVar;
        this.R1 = true;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            h41 j = j();
            if (qm6Var.m() == 1) {
                long j2 = qm6Var.j(0);
                if (j2 == uic.h(this.a).n) {
                    z31 G = j.G(2131624188, 5000, ul.U2(fg6.a0(null, null, 2131748630, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        z31 G2 = j.G(2131624029, 5000, ul.U2(fg6.a0(null, null, 2131748634, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        z31 G3 = j.G(2131624029, 5000, ul.U2(fg6.a0(null, null, 2131748634, qh7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                z31 Q = j.Q(2131624029, 36, ul.U2(fg6.G(qm6Var.m(), "LinkSharedToManyChats", Integer.valueOf(qm6Var.m()))));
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
    public final void H0(View view) {
        djb djbVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof tla) {
                djbVar = fjb.b((tla) view);
            } else {
                djbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            m2b m2bVar = this.Q2;
            k97 k97Var = m2bVar.y2;
            if (k97Var != null) {
                arrayList.add(k97Var);
            } else if (m2bVar.m1() instanceof TL_stars.TL_starGiftUnique) {
                long e = uic.h(m2bVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = qh7.s1(m2bVar.a).y1(e);
                tL_messageService.from_id = qh7.s1(m2bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(m2bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) m2bVar.m1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                k97 k97Var2 = new k97(m2bVar.a, tL_messageService, false, false);
                k97Var2.M5();
                arrayList.add(k97Var2);
            } else {
                return;
            }
            kjb D = kjb.D(launchActivity, m2bVar.a);
            D.S = new fv1(m2bVar, D, view, (byte) 1);
            D.U(djbVar, ufb.x(arrayList));
        }
    }
}
