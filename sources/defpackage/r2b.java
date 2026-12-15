package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class r2b extends tna {
    public final s4b Q2;

    public r2b(s4b s4bVar, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, yxbVar);
        this.Q2 = s4bVar;
        this.R1 = true;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            m41 j = j();
            if (to6Var.m() == 1) {
                long j2 = to6Var.j(0);
                if (j2 == dlc.h(this.a).n) {
                    e41 G = j.G(2131624188, 5000, bm.V2(hi6.a0(null, null, 2131748604, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = lj7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        e41 G2 = j.G(2131624029, 5000, bm.V2(hi6.a0(null, null, 2131748608, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        e41 G3 = j.G(2131624029, 5000, bm.V2(hi6.a0(null, null, 2131748608, lj7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                e41 Q = j.Q(2131624029, 36, bm.V2(hi6.G(to6Var.m(), "LinkSharedToManyChats", Integer.valueOf(to6Var.m()))));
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
        nlb nlbVar;
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            if (view instanceof wna) {
                nlbVar = plb.b((wna) view);
            } else {
                nlbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            s4b s4bVar = this.Q2;
            ab7 ab7Var = s4bVar.B2;
            if (ab7Var != null) {
                arrayList.add(ab7Var);
            } else if (s4bVar.n1() instanceof TL_stars.TL_starGiftUnique) {
                long e = dlc.h(s4bVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = lj7.s1(s4bVar.a).y1(e);
                tL_messageService.from_id = lj7.s1(s4bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(s4bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) s4bVar.n1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                ab7 ab7Var2 = new ab7(s4bVar.a, tL_messageService, false, false);
                ab7Var2.P5();
                arrayList.add(ab7Var2);
            } else {
                return;
            }
            ulb D = ulb.D(launchActivity, s4bVar.a);
            D.S = new fv1(s4bVar, D, view, (byte) 1);
            D.U(nlbVar, dib.x(arrayList));
        }
    }
}
