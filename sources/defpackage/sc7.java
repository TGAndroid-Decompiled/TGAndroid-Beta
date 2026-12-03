package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class sc7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final zl6 c;

    public sc7(yg7 yg7Var, zl6 zl6Var, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = zl6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                yg7 yg7Var = this.b;
                zl6 zl6Var = this.c;
                eu7 notificationsController = yg7Var.getNotificationsController();
                notificationsController.getClass();
                if (zl6Var.m() != 0) {
                    for (int i = 0; i < zl6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) zl6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                s87 s87Var = (s87) arrayList.get(i2);
                                if (s87Var != null && (message = s87Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, s87Var.e1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    eu7.l0.c(new rp7(notificationsController, zl6Var, (byte) 13));
                }
                p4c p4cVar = yg7Var.h4;
                p4cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < zl6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) zl6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) p4cVar.e.f(p4c.p(((s87) arrayList2.get(i4)).e1(), -s87.B0(((s87) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((s87) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-s87.B0(((s87) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    p4cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                ol.d3(new sc7(this.b, this.c, (byte) 0));
                return;
            default:
                yg7 yg7Var2 = this.b;
                zl6 zl6Var2 = this.c;
                for (int i5 = 0; i5 < zl6Var2.m(); i5++) {
                    yg7Var2.y5(0, zl6Var2.j(i5), (ArrayList) zl6Var2.n(i5));
                }
                yg7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
