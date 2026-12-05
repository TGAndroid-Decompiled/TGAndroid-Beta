package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class ad7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final lm6 c;

    public ad7(kh7 kh7Var, lm6 lm6Var, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = lm6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                kh7 kh7Var = this.b;
                lm6 lm6Var = this.c;
                qv7 notificationsController = kh7Var.getNotificationsController();
                notificationsController.getClass();
                if (lm6Var.m() != 0) {
                    for (int i = 0; i < lm6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) lm6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                e97 e97Var = (e97) arrayList.get(i2);
                                if (e97Var != null && (message = e97Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, e97Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    qv7.l0.b(new mj7(notificationsController, lm6Var, (byte) 23));
                }
                e6c e6cVar = kh7Var.j4;
                e6cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < lm6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) lm6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) e6cVar.e.f(e6c.p(((e97) arrayList2.get(i4)).f1(), -e97.B0(((e97) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((e97) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-e97.B0(((e97) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    e6cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                pl.e3(new ad7(this.b, this.c, (byte) 0));
                return;
            default:
                kh7 kh7Var2 = this.b;
                lm6 lm6Var2 = this.c;
                for (int i5 = 0; i5 < lm6Var2.m(); i5++) {
                    kh7Var2.A5(0, lm6Var2.j(i5), (ArrayList) lm6Var2.n(i5));
                }
                kh7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
