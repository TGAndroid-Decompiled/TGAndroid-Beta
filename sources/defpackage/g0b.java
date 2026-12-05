package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class g0b extends fla {
    public final d2b Q2;

    public g0b(d2b d2bVar, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, hvbVar);
        this.Q2 = d2bVar;
        this.R1 = true;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            c41 j = j();
            if (lm6Var.m() == 1) {
                long j2 = lm6Var.j(0);
                if (j2 == nic.h(this.a).n) {
                    u31 G = j.G(2131624187, 5000, pl.U2(ag6.a0(null, null, 2131748629, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = kh7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        u31 G2 = j.G(2131624029, 5000, pl.U2(ag6.a0(null, null, 2131748633, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        u31 G3 = j.G(2131624029, 5000, pl.U2(ag6.a0(null, null, 2131748633, kh7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                u31 Q = j.Q(2131624029, 36, pl.U2(ag6.G(lm6Var.m(), "LinkSharedToManyChats", Integer.valueOf(lm6Var.m()))));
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
        uib uibVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof ila) {
                uibVar = wib.b((ila) view);
            } else {
                uibVar = null;
            }
            ArrayList arrayList = new ArrayList();
            d2b d2bVar = this.Q2;
            e97 e97Var = d2bVar.y2;
            if (e97Var != null) {
                arrayList.add(e97Var);
            } else if (d2bVar.m1() instanceof TL_stars.TL_starGiftUnique) {
                long e = nic.h(d2bVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = kh7.s1(d2bVar.a).y1(e);
                tL_messageService.from_id = kh7.s1(d2bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(d2bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) d2bVar.m1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                e97 e97Var2 = new e97(d2bVar.a, tL_messageService, false, false);
                e97Var2.M5();
                arrayList.add(e97Var2);
            } else {
                return;
            }
            bjb D = bjb.D(launchActivity, d2bVar.a);
            D.S = new av1(d2bVar, D, view, (byte) 1);
            D.U(uibVar, lfb.x(arrayList));
        }
    }
}
