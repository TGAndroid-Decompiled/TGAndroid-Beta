package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class pab extends tva {
    public final pcb T2;

    public pab(pcb pcbVar, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, f6cVar);
        this.T2 = pcbVar;
        this.U1 = true;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            d51 j = j();
            if (cu6Var.m() == 1) {
                long j2 = cu6Var.j(0);
                if (j2 == ztc.h(this.a).n) {
                    w41 G = j.G(2131624201, 5000, cm.V2(on6.a0(null, null, 2131748568, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        w41 G2 = j.G(2131624029, 5000, cm.V2(on6.a0(null, null, 2131748572, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        w41 G3 = j.G(2131624029, 5000, cm.V2(on6.a0(null, null, 2131748572, ep7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                w41 Q = j.Q(2131624029, 36, cm.V2(on6.G(cu6Var.m(), "LinkSharedToManyChats", Integer.valueOf(cu6Var.m()))));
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
        ktb ktbVar;
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            if (view instanceof xva) {
                ktbVar = mtb.b((xva) view);
            } else {
                ktbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            pcb pcbVar = this.T2;
            ug7 ug7Var = pcbVar.E2;
            if (ug7Var != null) {
                arrayList.add(ug7Var);
            } else if (pcbVar.o1() instanceof TL_stars.TL_starGiftUnique) {
                long e = ztc.h(pcbVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ep7.s1(pcbVar.a).y1(e);
                tL_messageService.from_id = ep7.s1(pcbVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(pcbVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) pcbVar.o1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                ug7 ug7Var2 = new ug7(pcbVar.a, tL_messageService, false, false);
                ug7Var2.S5();
                arrayList.add(ug7Var2);
            } else {
                return;
            }
            qtb D = qtb.D(launchActivity, pcbVar.a);
            D.V = new yv1(pcbVar, D, view, (byte) 1);
            D.U(ktbVar, aqb.x(arrayList));
        }
    }
}
