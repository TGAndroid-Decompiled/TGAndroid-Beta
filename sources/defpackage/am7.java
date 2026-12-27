package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class am7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final fv6 c;

    public am7(kq7 kq7Var, fv6 fv6Var, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = fv6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                kq7 kq7Var = this.b;
                fv6 fv6Var = this.c;
                c58 notificationsController = kq7Var.getNotificationsController();
                notificationsController.getClass();
                if (fv6Var.m() != 0) {
                    for (int i = 0; i < fv6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) fv6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                vh7 vh7Var = (vh7) arrayList.get(i2);
                                if (vh7Var != null && (message = vh7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, vh7Var.i1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    c58.o0.b(new y18(notificationsController, fv6Var, (byte) 8));
                }
                u2e u2eVar = kq7Var.m4;
                u2eVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < fv6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) fv6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) u2eVar.e.f(u2e.q(((vh7) arrayList2.get(i4)).i1(), -vh7.E0(((vh7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((vh7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-vh7.E0(((vh7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    u2eVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                an.h3(new am7(this.b, this.c, (byte) 0));
                return;
            default:
                kq7 kq7Var2 = this.b;
                fv6 fv6Var2 = this.c;
                for (int i5 = 0; i5 < fv6Var2.m(); i5++) {
                    kq7Var2.G5(0, fv6Var2.j(i5), (ArrayList) fv6Var2.n(i5));
                }
                kq7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
