package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class uva extends dha {
    public final sxa U2;

    public uva(sxa sxaVar, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, wqbVar);
        this.U2 = sxaVar;
        this.V1 = true;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            d41 j = j();
            if (zj6Var.m() == 1) {
                long j2 = zj6Var.j(0);
                if (j2 == aec.h(this.a).n) {
                    v31 G = j.G(2131624185, 5000, hm.S2(nd6.a0(null, null, 2131748608, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = N0.title;
                        }
                        v31 G2 = j.G(2131624029, 5000, hm.S2(nd6.a0(null, null, 2131748612, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        v31 G3 = j.G(2131624029, 5000, hm.S2(nd6.a0(null, null, 2131748612, ye7.t1(i3).Y1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                v31 Q = j.Q(2131624029, 36, hm.S2(nd6.G(zj6Var.m(), "LinkSharedToManyChats", Integer.valueOf(zj6Var.m()))));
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
        leb lebVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof hha) {
                lebVar = neb.b((hha) view);
            } else {
                lebVar = null;
            }
            ArrayList arrayList = new ArrayList();
            sxa sxaVar = this.U2;
            s67 s67Var = sxaVar.C2;
            if (s67Var != null) {
                arrayList.add(s67Var);
            } else if (sxaVar.s1() instanceof TL_stars.TL_starGiftUnique) {
                long e = aec.h(sxaVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ye7.t1(sxaVar.a).z1(e);
                tL_messageService.from_id = ye7.t1(sxaVar.a).z1(e);
                tL_messageService.date = ConnectionsManager.getInstance(sxaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) sxaVar.s1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                s67 s67Var2 = new s67(sxaVar.a, tL_messageService, false, false);
                s67Var2.K5();
                arrayList.add(s67Var2);
            } else {
                return;
            }
            seb D = seb.D(launchActivity, sxaVar.a);
            D.S = new yu1(sxaVar, D, view, (byte) 1);
            D.U(lebVar, zab.x(arrayList));
        }
    }
}
