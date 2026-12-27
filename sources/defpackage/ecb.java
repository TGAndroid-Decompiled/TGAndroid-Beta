package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class ecb extends bxa {
    public final geb T2;

    public ecb(geb gebVar, Context context, String str, String str2, krd krdVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, krdVar);
        this.T2 = gebVar;
        this.U1 = true;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            x51 j = j();
            if (fv6Var.m() == 1) {
                long j2 = fv6Var.j(0);
                if (j2 == mfe.h(this.a).n) {
                    q51 G = j.G(2131624202, 5000, an.X2(qo6.a0(null, null, 2131748525, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = O0.title;
                        }
                        q51 G2 = j.G(2131624029, 5000, an.X2(qo6.a0(null, null, 2131748529, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        q51 G3 = j.G(2131624029, 5000, an.X2(qo6.a0(null, null, 2131748529, kq7.w1(i3).b2(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                q51 Q = j.Q(2131624029, 36, an.X2(qo6.G(fv6Var.m(), "LinkSharedToManyChats", Integer.valueOf(fv6Var.m()))));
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
        fvb fvbVar;
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            if (view instanceof exa) {
                fvbVar = hvb.b((exa) view);
            } else {
                fvbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            geb gebVar = this.T2;
            vh7 vh7Var = gebVar.E2;
            if (vh7Var != null) {
                arrayList.add(vh7Var);
            } else if (gebVar.q1() instanceof TL_stars.TL_starGiftUnique) {
                long e = mfe.h(gebVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = kq7.w1(gebVar.a).C1(e);
                tL_messageService.from_id = kq7.w1(gebVar.a).C1(e);
                tL_messageService.date = ConnectionsManager.getInstance(gebVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) gebVar.q1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                vh7 vh7Var2 = new vh7(gebVar.a, tL_messageService, false, false);
                vh7Var2.Z5();
                arrayList.add(vh7Var2);
            } else {
                return;
            }
            lvb D = lvb.D(launchActivity, gebVar.a);
            D.V = new qw1(gebVar, D, view, (byte) 1);
            D.U(fvbVar, urb.x(arrayList));
        }
    }
}
