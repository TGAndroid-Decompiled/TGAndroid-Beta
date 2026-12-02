package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class aya extends jja {
    public final xza Q2;

    public aya(xza xzaVar, Context context, String str, String str2, atb atbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, atbVar);
        this.Q2 = xzaVar;
        this.R1 = true;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            p31 j = j();
            if (fl6Var.m() == 1) {
                long j2 = fl6Var.j(0);
                if (j2 == dgc.h(this.a).n) {
                    h31 G = j.G(2131624187, 5000, gl.T2(ue6.a0(null, null, 2131748629, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        h31 G2 = j.G(2131624029, 5000, gl.T2(ue6.a0(null, null, 2131748633, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        h31 G3 = j.G(2131624029, 5000, gl.T2(ue6.a0(null, null, 2131748633, fg7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                h31 Q = j.Q(2131624029, 36, gl.T2(ue6.G(fl6Var.m(), "LinkSharedToManyChats", Integer.valueOf(fl6Var.m()))));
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
        ogb ogbVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof mja) {
                ogbVar = qgb.b((mja) view);
            } else {
                ogbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            xza xzaVar = this.Q2;
            z77 z77Var = xzaVar.y2;
            if (z77Var != null) {
                arrayList.add(z77Var);
            } else if (xzaVar.m1() instanceof TL_stars.TL_starGiftUnique) {
                long e = dgc.h(xzaVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = fg7.s1(xzaVar.a).y1(e);
                tL_messageService.from_id = fg7.s1(xzaVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(xzaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) xzaVar.m1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                z77 z77Var2 = new z77(xzaVar.a, tL_messageService, false, false);
                z77Var2.K5();
                arrayList.add(z77Var2);
            } else {
                return;
            }
            vgb D = vgb.D(launchActivity, xzaVar.a);
            D.S = new nu1(xzaVar, D, view, (byte) 1);
            D.U(ogbVar, ddb.x(arrayList));
        }
    }
}
