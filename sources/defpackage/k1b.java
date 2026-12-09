package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class k1b extends nma {
    public final h3b Q2;

    public k1b(h3b h3bVar, Context context, String str, String str2, iwb iwbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, iwbVar);
        this.Q2 = h3bVar;
        this.R1 = true;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            m41 j = j();
            if (wn6Var.m() == 1) {
                long j2 = wn6Var.j(0);
                if (j2 == njc.h(this.a).n) {
                    e41 G = j.G(2131624188, 5000, bm.V2(kh6.a0(null, null, 2131748621, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        e41 G2 = j.G(2131624029, 5000, bm.V2(kh6.a0(null, null, 2131748625, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        e41 G3 = j.G(2131624029, 5000, bm.V2(kh6.a0(null, null, 2131748625, xi7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                e41 Q = j.Q(2131624029, 36, bm.V2(kh6.G(wn6Var.m(), "LinkSharedToManyChats", Integer.valueOf(wn6Var.m()))));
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
        zjb zjbVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof qma) {
                zjbVar = bkb.b((qma) view);
            } else {
                zjbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            h3b h3bVar = this.Q2;
            pa7 pa7Var = h3bVar.y2;
            if (pa7Var != null) {
                arrayList.add(pa7Var);
            } else if (h3bVar.m1() instanceof TL_stars.TL_starGiftUnique) {
                long e = njc.h(h3bVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = xi7.s1(h3bVar.a).y1(e);
                tL_messageService.from_id = xi7.s1(h3bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(h3bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) h3bVar.m1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                pa7 pa7Var2 = new pa7(h3bVar.a, tL_messageService, false, false);
                pa7Var2.M5();
                arrayList.add(pa7Var2);
            } else {
                return;
            }
            gkb D = gkb.D(launchActivity, h3bVar.a);
            D.S = new jv1(h3bVar, D, view, (byte) 1);
            D.U(zjbVar, pgb.x(arrayList));
        }
    }
}
