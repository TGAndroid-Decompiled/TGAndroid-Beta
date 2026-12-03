package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class sya extends yja {
    public final p0b Q2;

    public sya(p0b p0bVar, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, rtbVar);
        this.Q2 = p0bVar;
        this.R1 = true;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            b41 j = j();
            if (zl6Var.m() == 1) {
                long j2 = zl6Var.j(0);
                if (j2 == xgc.h(this.a).n) {
                    t31 G = j.G(2131624187, 5000, ol.T2(of6.a0(null, null, 2131748629, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        t31 G2 = j.G(2131624029, 5000, ol.T2(of6.a0(null, null, 2131748633, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        t31 G3 = j.G(2131624029, 5000, ol.T2(of6.a0(null, null, 2131748633, yg7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                t31 Q = j.Q(2131624029, 36, ol.T2(of6.G(zl6Var.m(), "LinkSharedToManyChats", Integer.valueOf(zl6Var.m()))));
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
        ghb ghbVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof bka) {
                ghbVar = ihb.b((bka) view);
            } else {
                ghbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            p0b p0bVar = this.Q2;
            s87 s87Var = p0bVar.y2;
            if (s87Var != null) {
                arrayList.add(s87Var);
            } else if (p0bVar.m1() instanceof TL_stars.TL_starGiftUnique) {
                long e = xgc.h(p0bVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = yg7.s1(p0bVar.a).y1(e);
                tL_messageService.from_id = yg7.s1(p0bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(p0bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) p0bVar.m1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                s87 s87Var2 = new s87(p0bVar.a, tL_messageService, false, false);
                s87Var2.L5();
                arrayList.add(s87Var2);
            } else {
                return;
            }
            nhb D = nhb.D(launchActivity, p0bVar.a);
            D.S = new av1(p0bVar, D, view, (byte) 1);
            D.U(ghbVar, vdb.x(arrayList));
        }
    }
}
