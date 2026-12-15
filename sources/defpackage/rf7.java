package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class rf7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final to6 c;

    public rf7(lj7 lj7Var, to6 to6Var, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = to6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                lj7 lj7Var = this.b;
                to6 to6Var = this.c;
                px7 notificationsController = lj7Var.getNotificationsController();
                notificationsController.getClass();
                if (to6Var.m() != 0) {
                    for (int i = 0; i < to6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) to6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                ab7 ab7Var = (ab7) arrayList.get(i2);
                                if (ab7Var != null && (message = ab7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, ab7Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    px7.l0.b(new fl7(notificationsController, to6Var, (byte) 25));
                }
                z8c z8cVar = lj7Var.j4;
                z8cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < to6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) to6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) z8cVar.e.f(z8c.p(((ab7) arrayList2.get(i4)).f1(), -ab7.B0(((ab7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((ab7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-ab7.B0(((ab7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    z8cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                bm.f3(new rf7(this.b, this.c, (byte) 0));
                return;
            default:
                lj7 lj7Var2 = this.b;
                to6 to6Var2 = this.c;
                for (int i5 = 0; i5 < to6Var2.m(); i5++) {
                    lj7Var2.A5(0, to6Var2.j(i5), (ArrayList) to6Var2.n(i5));
                }
                lj7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
