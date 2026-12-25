package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class vl7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final jv6 c;

    public vl7(cq7 cq7Var, jv6 jv6Var, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = jv6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                cq7 cq7Var = this.b;
                jv6 jv6Var = this.c;
                t48 notificationsController = cq7Var.getNotificationsController();
                notificationsController.getClass();
                if (jv6Var.m() != 0) {
                    for (int i = 0; i < jv6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) jv6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                qh7 qh7Var = (qh7) arrayList.get(i2);
                                if (qh7Var != null && (message = qh7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, qh7Var.i1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    t48.o0.b(new t18(notificationsController, jv6Var, (byte) 7));
                }
                gic gicVar = cq7Var.m4;
                gicVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < jv6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) jv6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) gicVar.e.f(gic.q(((qh7) arrayList2.get(i4)).i1(), -qh7.E0(((qh7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((qh7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-qh7.E0(((qh7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    gicVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                cn.g3(new vl7(this.b, this.c, (byte) 0));
                return;
            default:
                cq7 cq7Var2 = this.b;
                jv6 jv6Var2 = this.c;
                for (int i5 = 0; i5 < jv6Var2.m(); i5++) {
                    cq7Var2.F5(0, jv6Var2.j(i5), (ArrayList) jv6Var2.n(i5));
                }
                cq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
