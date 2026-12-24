package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class mg7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final kp6 c;

    public mg7(pk7 pk7Var, kp6 kp6Var, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = kp6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                pk7 pk7Var = this.b;
                kp6 kp6Var = this.c;
                vy7 notificationsController = pk7Var.getNotificationsController();
                notificationsController.getClass();
                if (kp6Var.m() != 0) {
                    for (int i = 0; i < kp6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) kp6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                fc7 fc7Var = (fc7) arrayList.get(i2);
                                if (fc7Var != null && (message = fc7Var.k) != null) {
                                    TLRPC.MessageAction messageAction = message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                                        if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, fc7Var.i1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    vy7.l0.b(new im7(notificationsController, kp6Var, (byte) 28));
                }
                sbc sbcVar = pk7Var.j4;
                sbcVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < kp6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) kp6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) sbcVar.e.f(sbc.q(((fc7) arrayList2.get(i4)).i1(), -fc7.E0(((fc7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((fc7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-fc7.E0(((fc7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    sbcVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                bm.g3(new mg7(this.b, this.c, (byte) 0));
                return;
            default:
                pk7 pk7Var2 = this.b;
                kp6 kp6Var2 = this.c;
                for (int i5 = 0; i5 < kp6Var2.m(); i5++) {
                    pk7Var2.C5(0, kp6Var2.j(i5), (ArrayList) kp6Var2.n(i5));
                }
                pk7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
