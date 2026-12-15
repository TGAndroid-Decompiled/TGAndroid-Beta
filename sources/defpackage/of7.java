package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class of7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final ro6 c;

    public of7(ij7 ij7Var, ro6 ro6Var, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = ro6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                ij7 ij7Var = this.b;
                ro6 ro6Var = this.c;
                mx7 notificationsController = ij7Var.getNotificationsController();
                notificationsController.getClass();
                if (ro6Var.m() != 0) {
                    for (int i = 0; i < ro6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) ro6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                xa7 xa7Var = (xa7) arrayList.get(i2);
                                if (xa7Var != null && (message = xa7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, xa7Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    mx7.l0.b(new cl7(notificationsController, ro6Var, (byte) 24));
                }
                s8c s8cVar = ij7Var.j4;
                s8cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < ro6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) ro6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) s8cVar.e.f(s8c.p(((xa7) arrayList2.get(i4)).f1(), -xa7.B0(((xa7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((xa7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-xa7.B0(((xa7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s8cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                bm.f3(new of7(this.b, this.c, (byte) 0));
                return;
            default:
                ij7 ij7Var2 = this.b;
                ro6 ro6Var2 = this.c;
                for (int i5 = 0; i5 < ro6Var2.m(); i5++) {
                    ij7Var2.A5(0, ro6Var2.j(i5), (ArrayList) ro6Var2.n(i5));
                }
                ij7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
