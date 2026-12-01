package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class ac7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final fl6 c;

    public ac7(fg7 fg7Var, fl6 fl6Var, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = fl6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                fg7 fg7Var = this.b;
                fl6 fl6Var = this.c;
                pt7 notificationsController = fg7Var.getNotificationsController();
                notificationsController.getClass();
                if (fl6Var.m() != 0) {
                    for (int i = 0; i < fl6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) fl6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                z77 z77Var = (z77) arrayList.get(i2);
                                if (z77Var != null && (message = z77Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, z77Var.e1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    pt7.l0.c(new cp7(notificationsController, fl6Var, (byte) 13));
                }
                x3c x3cVar = fg7Var.h4;
                x3cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < fl6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) fl6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) x3cVar.e.f(x3c.p(((z77) arrayList2.get(i4)).e1(), -z77.B0(((z77) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((z77) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-z77.B0(((z77) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    x3cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                gl.d3(new ac7(this.b, this.c, (byte) 0));
                return;
            default:
                fg7 fg7Var2 = this.b;
                fl6 fl6Var2 = this.c;
                for (int i5 = 0; i5 < fl6Var2.m(); i5++) {
                    fg7Var2.z5(0, fl6Var2.j(i5), (ArrayList) fl6Var2.n(i5));
                }
                fg7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
