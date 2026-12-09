package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class df7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final wn6 c;

    public df7(xi7 xi7Var, wn6 wn6Var, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = wn6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                xi7 xi7Var = this.b;
                wn6 wn6Var = this.c;
                cx7 notificationsController = xi7Var.getNotificationsController();
                notificationsController.getClass();
                if (wn6Var.m() != 0) {
                    for (int i = 0; i < wn6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) wn6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                pa7 pa7Var = (pa7) arrayList.get(i2);
                                if (pa7Var != null && (message = pa7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, pa7Var.f1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    cx7.l0.b(new sk7(notificationsController, wn6Var, (byte) 25));
                }
                f7c f7cVar = xi7Var.j4;
                f7cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < wn6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) wn6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) f7cVar.e.f(f7c.p(((pa7) arrayList2.get(i4)).f1(), -pa7.B0(((pa7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((pa7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-pa7.B0(((pa7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    f7cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                bm.f3(new df7(this.b, this.c, (byte) 0));
                return;
            default:
                xi7 xi7Var2 = this.b;
                wn6 wn6Var2 = this.c;
                for (int i5 = 0; i5 < wn6Var2.m(); i5++) {
                    xi7Var2.A5(0, wn6Var2.j(i5), (ArrayList) wn6Var2.n(i5));
                }
                xi7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
