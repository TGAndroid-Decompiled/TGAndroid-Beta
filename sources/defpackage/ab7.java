package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class ab7 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final ik6 c;

    public ab7(ef7 ef7Var, ik6 ik6Var, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = ik6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                ef7 ef7Var = this.b;
                ik6 ik6Var = this.c;
                ls7 notificationsController = ef7Var.getNotificationsController();
                notificationsController.getClass();
                if (ik6Var.m() != 0) {
                    for (int i = 0; i < ik6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) ik6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                a77 a77Var = (a77) arrayList.get(i2);
                                if (a77Var != null && (message = a77Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, a77Var.e1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    ls7.l0.c(new co7(notificationsController, ik6Var, (byte) 13));
                }
                p2c p2cVar = ef7Var.h4;
                p2cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < ik6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) ik6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) p2cVar.e.f(p2c.p(((a77) arrayList2.get(i4)).e1(), -a77.B0(((a77) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((a77) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-a77.B0(((a77) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    p2cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                hl.d3(new ab7(this.b, this.c, (byte) 0));
                return;
            default:
                ef7 ef7Var2 = this.b;
                ik6 ik6Var2 = this.c;
                for (int i5 = 0; i5 < ik6Var2.m(); i5++) {
                    ef7Var2.z5(0, ik6Var2.j(i5), (ArrayList) ik6Var2.n(i5));
                }
                ef7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
