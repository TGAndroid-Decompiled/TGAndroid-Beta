package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class tya extends zja {
    public final q0b Q2;

    public tya(q0b q0bVar, Context context, String str, String str2, stb stbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, stbVar);
        this.Q2 = q0bVar;
        this.R1 = true;
    }

    @Override
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            b41 j = j();
            if (am6Var.m() == 1) {
                long j2 = am6Var.j(0);
                if (j2 == ygc.h(this.a).n) {
                    t31 G = j.G(2131624187, 5000, ol.T2(pf6.a0(null, null, 2131748629, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = zg7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        t31 G2 = j.G(2131624029, 5000, ol.T2(pf6.a0(null, null, 2131748633, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        t31 G3 = j.G(2131624029, 5000, ol.T2(pf6.a0(null, null, 2131748633, zg7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                t31 Q = j.Q(2131624029, 36, ol.T2(pf6.G(am6Var.m(), "LinkSharedToManyChats", Integer.valueOf(am6Var.m()))));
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
        hhb hhbVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof cka) {
                hhbVar = jhb.b((cka) view);
            } else {
                hhbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            q0b q0bVar = this.Q2;
            t87 t87Var = q0bVar.y2;
            if (t87Var != null) {
                arrayList.add(t87Var);
            } else if (q0bVar.m1() instanceof TL_stars.TL_starGiftUnique) {
                long e = ygc.h(q0bVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = zg7.s1(q0bVar.a).y1(e);
                tL_messageService.from_id = zg7.s1(q0bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(q0bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) q0bVar.m1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                t87 t87Var2 = new t87(q0bVar.a, tL_messageService, false, false);
                t87Var2.L5();
                arrayList.add(t87Var2);
            } else {
                return;
            }
            ohb D = ohb.D(launchActivity, q0bVar.a);
            D.S = new av1(q0bVar, D, view, (byte) 1);
            D.U(hhbVar, wdb.x(arrayList));
        }
    }
}
