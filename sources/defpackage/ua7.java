package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class ua7 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final zj6 c;

    public ua7(ye7 ye7Var, zj6 zj6Var, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = zj6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                ye7 ye7Var = this.b;
                zj6 zj6Var = this.c;
                nr7 notificationsController = ye7Var.getNotificationsController();
                notificationsController.getClass();
                if (zj6Var.m() != 0) {
                    for (int i = 0; i < zj6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) zj6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                s67 s67Var = (s67) arrayList.get(i2);
                                if (s67Var != null && (message = s67Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, s67Var.e1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    nr7.l0.c(new vn7(notificationsController, zj6Var, (byte) 9));
                }
                s1c s1cVar = ye7Var.h4;
                s1cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < zj6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) zj6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) s1cVar.e.f(s1c.p(((s67) arrayList2.get(i4)).e1(), -s67.B0(((s67) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((s67) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-s67.B0(((s67) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s1cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                hm.c3(new ua7(this.b, this.c, (byte) 0));
                return;
            default:
                ye7 ye7Var2 = this.b;
                zj6 zj6Var2 = this.c;
                for (int i5 = 0; i5 < zj6Var2.m(); i5++) {
                    ye7Var2.A5(0, zj6Var2.j(i5), (ArrayList) zj6Var2.n(i5));
                }
                ye7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
