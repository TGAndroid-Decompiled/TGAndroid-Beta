package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class mm7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final mv6 c;

    public mm7(pq7 pq7Var, mv6 mv6Var, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = mv6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                pq7 pq7Var = this.b;
                mv6 mv6Var = this.c;
                h58 notificationsController = pq7Var.getNotificationsController();
                notificationsController.getClass();
                if (mv6Var.m() != 0) {
                    for (int i = 0; i < mv6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) mv6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                fi7 fi7Var = (fi7) arrayList.get(i2);
                                if (fi7Var != null && (message = fi7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, fi7Var.i1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    h58.o0.b(new d28(notificationsController, mv6Var, (byte) 8));
                }
                qjc qjcVar = pq7Var.m4;
                qjcVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < mv6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) mv6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) qjcVar.e.f(qjc.q(((fi7) arrayList2.get(i4)).i1(), -fi7.E0(((fi7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((fi7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-fi7.E0(((fi7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    qjcVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                cn.g3(new mm7(this.b, this.c, (byte) 0));
                return;
            default:
                pq7 pq7Var2 = this.b;
                mv6 mv6Var2 = this.c;
                for (int i5 = 0; i5 < mv6Var2.m(); i5++) {
                    pq7Var2.E5(0, mv6Var2.j(i5), (ArrayList) mv6Var2.n(i5));
                }
                pq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
