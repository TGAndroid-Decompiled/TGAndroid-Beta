package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class uf7 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final wo6 c;

    public uf7(oj7 oj7Var, wo6 wo6Var, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = wo6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                oj7 oj7Var = this.b;
                wo6 wo6Var = this.c;
                sx7 notificationsController = oj7Var.getNotificationsController();
                notificationsController.getClass();
                if (wo6Var.m() != 0) {
                    for (int i = 0; i < wo6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) wo6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                db7 db7Var = (db7) arrayList.get(i2);
                                if (db7Var != null && (message = db7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, db7Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    sx7.l0.b(new il7(notificationsController, wo6Var, (byte) 25));
                }
                d9c d9cVar = oj7Var.j4;
                d9cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < wo6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) wo6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) d9cVar.e.f(d9c.p(((db7) arrayList2.get(i4)).f1(), -db7.B0(((db7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((db7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-db7.B0(((db7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    d9cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                bm.f3(new uf7(this.b, this.c, (byte) 0));
                return;
            default:
                oj7 oj7Var2 = this.b;
                wo6 wo6Var2 = this.c;
                for (int i5 = 0; i5 < wo6Var2.m(); i5++) {
                    oj7Var2.A5(0, wo6Var2.j(i5), (ArrayList) wo6Var2.n(i5));
                }
                oj7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
