package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class sf7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final uo6 c;

    public sf7(mj7 mj7Var, uo6 uo6Var, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = uo6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                mj7 mj7Var = this.b;
                uo6 uo6Var = this.c;
                qx7 notificationsController = mj7Var.getNotificationsController();
                notificationsController.getClass();
                if (uo6Var.m() != 0) {
                    for (int i = 0; i < uo6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) uo6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                bb7 bb7Var = (bb7) arrayList.get(i2);
                                if (bb7Var != null && (message = bb7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, bb7Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    qx7.l0.b(new gl7(notificationsController, uo6Var, (byte) 25));
                }
                b9c b9cVar = mj7Var.j4;
                b9cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < uo6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) uo6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) b9cVar.e.f(b9c.p(((bb7) arrayList2.get(i4)).f1(), -bb7.B0(((bb7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((bb7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-bb7.B0(((bb7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    b9cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                bm.f3(new sf7(this.b, this.c, (byte) 0));
                return;
            default:
                mj7 mj7Var2 = this.b;
                uo6 uo6Var2 = this.c;
                for (int i5 = 0; i5 < uo6Var2.m(); i5++) {
                    mj7Var2.A5(0, uo6Var2.j(i5), (ArrayList) uo6Var2.n(i5));
                }
                mj7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
