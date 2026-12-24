package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class p4b extends tpa {
    public final o6b Q2;

    public p4b(o6b o6bVar, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, k0cVar);
        this.Q2 = o6bVar;
        this.R1 = true;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            j41 j = j();
            if (kp6Var.m() == 1) {
                long j2 = kp6Var.j(0);
                if (j2 == znc.h(this.a).n) {
                    b41 G = j.G(2131624189, 5000, bm.W2(wi6.a0(null, null, 2131748555, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        b41 G2 = j.G(2131624029, 5000, bm.W2(wi6.a0(null, null, 2131748559, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        b41 G3 = j.G(2131624029, 5000, bm.W2(wi6.a0(null, null, 2131748559, pk7.u1(i3).Z1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                b41 Q = j.Q(2131624029, 36, bm.W2(wi6.G(kp6Var.m(), "LinkSharedToManyChats", Integer.valueOf(kp6Var.m()))));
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
        rnb rnbVar;
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            if (view instanceof wpa) {
                rnbVar = tnb.b((wpa) view);
            } else {
                rnbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            o6b o6bVar = this.Q2;
            fc7 fc7Var = o6bVar.B2;
            if (fc7Var != null) {
                arrayList.add(fc7Var);
            } else if (o6bVar.q1() instanceof TL_stars.TL_starGiftUnique) {
                long e = znc.h(o6bVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = pk7.u1(o6bVar.a).A1(e);
                tL_messageService.from_id = pk7.u1(o6bVar.a).A1(e);
                tL_messageService.date = ConnectionsManager.getInstance(o6bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) o6bVar.q1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                fc7 fc7Var2 = new fc7(o6bVar.a, tL_messageService, false, false);
                fc7Var2.X5();
                arrayList.add(fc7Var2);
            } else {
                return;
            }
            xnb D = xnb.D(launchActivity, o6bVar.a);
            D.S = new yu1(o6bVar, D, view, (byte) 1);
            D.U(rnbVar, hkb.x(arrayList));
        }
    }
}
