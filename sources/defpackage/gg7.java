package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;
public final class gg7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final sp6 c;

    public gg7(mk7 mk7Var, sp6 sp6Var, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = sp6Var;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                mk7 mk7Var = this.b;
                sp6 sp6Var = this.c;
                dz7 notificationsController = mk7Var.getNotificationsController();
                notificationsController.getClass();
                if (sp6Var.m() != 0) {
                    for (int i = 0; i < sp6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) sp6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                dc7 dc7Var = (dc7) arrayList.get(i2);
                                if (dc7Var != null && (message = dc7Var.k) != null) {
                                    aec aecVar = message.action;
                                    if (aecVar instanceof yec) {
                                        yec yecVar = (yec) aecVar;
                                        if (yecVar.active || yecVar.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, dc7Var.j1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    dz7.o0.b(new lv7(notificationsController, sp6Var, (byte) 10));
                }
                wwe wweVar = mk7Var.m4;
                wweVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < sp6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) sp6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) wweVar.e.f(wwe.q(((dc7) arrayList2.get(i4)).j1(), -dc7.E0(((dc7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((dc7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-dc7.E0(((dc7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    wweVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                nm.h3(new gg7(this.b, this.c, (byte) 0));
                return;
            default:
                mk7 mk7Var2 = this.b;
                sp6 sp6Var2 = this.c;
                for (int i5 = 0; i5 < sp6Var2.m(); i5++) {
                    mk7Var2.E5(0, sp6Var2.j(i5), (ArrayList) sp6Var2.n(i5));
                }
                mk7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
