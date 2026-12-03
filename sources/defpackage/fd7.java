package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class fd7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final bm6 c;

    public fd7(ah7 ah7Var, bm6 bm6Var, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = bm6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                ah7 ah7Var = this.b;
                bm6 bm6Var = this.c;
                fu7 notificationsController = ah7Var.getNotificationsController();
                notificationsController.getClass();
                if (bm6Var.m() != 0) {
                    for (int i = 0; i < bm6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) bm6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                u87 u87Var = (u87) arrayList.get(i2);
                                if (u87Var != null && (message = u87Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, u87Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    fu7.l0.b(new sp7(notificationsController, bm6Var, (byte) 13));
                }
                q4c q4cVar = ah7Var.j4;
                q4cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) bm6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) q4cVar.e.f(q4c.p(((u87) arrayList2.get(i4)).f1(), -u87.B0(((u87) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((u87) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-u87.B0(((u87) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    q4cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                pl.e3(new fd7(this.b, this.c, (byte) 0));
                return;
            default:
                ah7 ah7Var2 = this.b;
                bm6 bm6Var2 = this.c;
                for (int i5 = 0; i5 < bm6Var2.m(); i5++) {
                    ah7Var2.A5(0, bm6Var2.j(i5), (ArrayList) bm6Var2.n(i5));
                }
                ah7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
