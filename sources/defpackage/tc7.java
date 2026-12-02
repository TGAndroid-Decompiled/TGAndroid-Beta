package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class tc7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final am6 c;

    public tc7(zg7 zg7Var, am6 am6Var, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = am6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                zg7 zg7Var = this.b;
                am6 am6Var = this.c;
                fu7 notificationsController = zg7Var.getNotificationsController();
                notificationsController.getClass();
                if (am6Var.m() != 0) {
                    for (int i = 0; i < am6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) am6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                t87 t87Var = (t87) arrayList.get(i2);
                                if (t87Var != null && (message = t87Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, t87Var.e1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    fu7.l0.c(new sp7(notificationsController, am6Var, (byte) 13));
                }
                q4c q4cVar = zg7Var.h4;
                q4cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < am6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) am6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) q4cVar.e.f(q4c.p(((t87) arrayList2.get(i4)).e1(), -t87.B0(((t87) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((t87) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-t87.B0(((t87) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    q4cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                ol.d3(new tc7(this.b, this.c, (byte) 0));
                return;
            default:
                zg7 zg7Var2 = this.b;
                am6 am6Var2 = this.c;
                for (int i5 = 0; i5 < am6Var2.m(); i5++) {
                    zg7Var2.y5(0, am6Var2.j(i5), (ArrayList) am6Var2.n(i5));
                }
                zg7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
