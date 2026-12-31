package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
public final class fc7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final bm6 c;

    public fc7(gg7 gg7Var, bm6 bm6Var, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = bm6Var;
    }

    @Override
    public final void run() {
        fac facVar;
        switch (this.a) {
            case 0:
                gg7 gg7Var = this.b;
                bm6 bm6Var = this.c;
                vu7 notificationsController = gg7Var.getNotificationsController();
                notificationsController.getClass();
                if (bm6Var.m() != 0) {
                    for (int i = 0; i < bm6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) bm6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                z77 z77Var = (z77) arrayList.get(i2);
                                if (z77Var != null && (facVar = z77Var.k) != null) {
                                    gac gacVar = facVar.action;
                                    if (gacVar instanceof gbc) {
                                        gbc gbcVar = (gbc) gacVar;
                                        if (gbcVar.active || gbcVar.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, z77Var.j1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    vu7.o0.b(new dr7(notificationsController, bm6Var, (byte) 10));
                }
                r5f r5fVar = gg7Var.m4;
                r5fVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) bm6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        fyb fybVar = (fyb) r5fVar.e.f(r5f.q(((z77) arrayList2.get(i4)).j1(), -z77.E0(((z77) arrayList2.get(i4)).k)));
                        if (fybVar != null) {
                            fybVar.topMessage = ((z77) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-z77.E0(((z77) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    r5fVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 1:
                pm.h3(new fc7(this.b, this.c, (byte) 0));
                return;
            default:
                gg7 gg7Var2 = this.b;
                bm6 bm6Var2 = this.c;
                for (int i5 = 0; i5 < bm6Var2.m(); i5++) {
                    gg7Var2.E5(0, bm6Var2.j(i5), (ArrayList) bm6Var2.n(i5));
                }
                gg7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
        }
    }
}
