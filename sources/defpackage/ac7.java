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
    public final gl6 c;

    public ac7(fg7 fg7Var, gl6 gl6Var, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = gl6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                fg7 fg7Var = this.b;
                gl6 gl6Var = this.c;
                ot7 notificationsController = fg7Var.getNotificationsController();
                notificationsController.getClass();
                if (gl6Var.m() != 0) {
                    for (int i = 0; i < gl6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) gl6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                a87 a87Var = (a87) arrayList.get(i2);
                                if (a87Var != null && (message = a87Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, a87Var.e1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    ot7.l0.c(new cp7(notificationsController, gl6Var, (byte) 12));
                }
                v3c v3cVar = fg7Var.h4;
                v3cVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < gl6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) gl6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) v3cVar.e.f(v3c.p(((a87) arrayList2.get(i4)).e1(), -a87.B0(((a87) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((a87) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-a87.B0(((a87) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    v3cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                gl.d3(new ac7(this.b, this.c, (byte) 0));
                return;
            default:
                fg7 fg7Var2 = this.b;
                gl6 gl6Var2 = this.c;
                for (int i5 = 0; i5 < gl6Var2.m(); i5++) {
                    fg7Var2.z5(0, gl6Var2.j(i5), (ArrayList) gl6Var2.n(i5));
                }
                fg7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
