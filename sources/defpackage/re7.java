package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class re7 implements Runnable {
    public final byte a;
    public final li7 b;
    public final vn6 c;

    public re7(li7 li7Var, vn6 vn6Var, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = vn6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                li7 li7Var = this.b;
                vn6 vn6Var = this.c;
                pw7 notificationsController = li7Var.getNotificationsController();
                notificationsController.getClass();
                if (vn6Var.m() != 0) {
                    for (int i = 0; i < vn6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) vn6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                ca7 ca7Var = (ca7) arrayList.get(i2);
                                if (ca7Var != null && (message = ca7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, ca7Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    pw7.l0.b(new fk7(notificationsController, vn6Var, (byte) 25));
                }
                z6c z6cVar = li7Var.j4;
                z6cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < vn6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) vn6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) z6cVar.e.f(z6c.p(((ca7) arrayList2.get(i4)).f1(), -ca7.B0(((ca7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((ca7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-ca7.B0(((ca7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    z6cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                am.f3(new re7(this.b, this.c, (byte) 0));
                return;
            default:
                li7 li7Var2 = this.b;
                vn6 vn6Var2 = this.c;
                for (int i5 = 0; i5 < vn6Var2.m(); i5++) {
                    li7Var2.A5(0, vn6Var2.j(i5), (ArrayList) vn6Var2.n(i5));
                }
                li7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
