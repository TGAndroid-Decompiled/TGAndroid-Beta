package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class nva extends xga {
    public final kxa U2;

    public nva(kxa kxaVar, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, kqbVar);
        this.U2 = kxaVar;
        this.V1 = true;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            e31 j = j();
            if (ej6Var.m() == 1) {
                long j2 = ej6Var.j(0);
                if (j2 == pdc.h(this.a).n) {
                    w21 G = j.G(2131624187, 5000, gl.T2(sc6.a0(null, null, 2131748632, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = ce7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        w21 G2 = j.G(2131624029, 5000, gl.T2(sc6.a0(null, null, 2131748636, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        w21 G3 = j.G(2131624029, 5000, gl.T2(sc6.a0(null, null, 2131748636, ce7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                w21 Q = j.Q(2131624029, 36, gl.T2(sc6.G(ej6Var.m(), "LinkSharedToManyChats", Integer.valueOf(ej6Var.m()))));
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
    public final void N0(View view) {
        ceb cebVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof aha) {
                cebVar = eeb.b((aha) view);
            } else {
                cebVar = null;
            }
            ArrayList arrayList = new ArrayList();
            kxa kxaVar = this.U2;
            y57 y57Var = kxaVar.C2;
            if (y57Var != null) {
                arrayList.add(y57Var);
            } else if (kxaVar.s1() instanceof TL_stars.TL_starGiftUnique) {
                long e = pdc.h(kxaVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ce7.s1(kxaVar.a).y1(e);
                tL_messageService.from_id = ce7.s1(kxaVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(kxaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) kxaVar.s1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                y57 y57Var2 = new y57(kxaVar.a, tL_messageService, false, false);
                y57Var2.K5();
                arrayList.add(y57Var2);
            } else {
                return;
            }
            jeb D = jeb.D(launchActivity, kxaVar.a);
            D.S = new bu1(kxaVar, D, view, (byte) 1);
            D.U(cebVar, rab.x(arrayList));
        }
    }
}
